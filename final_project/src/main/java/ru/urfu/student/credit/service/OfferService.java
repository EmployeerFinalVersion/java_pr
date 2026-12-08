package ru.urfu.student.credit.service;

import ru.urfu.student.credit.model.BankOffer;
import ru.urfu.student.credit.storage.OfferStorageService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OfferService {

    private final OfferStorageService storage;
    private final List<BankOffer> offers;

    public OfferService(OfferStorageService storage) throws IOException {
        this.storage = storage;
        this.offers = new ArrayList<>(storage.loadOffers());
    }

    public List<BankOffer> getOffers() {
        return new ArrayList<>(offers);
    }

    public void addOffer(BankOffer offer) throws IOException {
        offers.add(offer);
        storage.saveOffers(offers);
    }
}
