package ru.urfu.student.credit.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ru.urfu.student.credit.model.BankOffer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class OfferStorageService {
    private final ObjectMapper mapper;
    private final Path filePath;

    public OfferStorageService(Path filePath) {
        this.filePath = filePath;

        this.mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public List<BankOffer> loadOffers() throws IOException {
        if (Files.notExists(filePath) || Files.size(filePath) == 0) {
            return new ArrayList<>();
        }

        return mapper.readValue(filePath.toFile(), new TypeReference<List<BankOffer>>() {});
    }

    public void saveOffers(List<BankOffer> offers) throws IOException {
        Path parent = filePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }
        mapper.writeValue(filePath.toFile(), offers);
    }
}
