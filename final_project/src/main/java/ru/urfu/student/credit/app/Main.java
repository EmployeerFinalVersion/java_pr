package ru.urfu.student.credit.app;

import ru.urfu.student.credit.service.LoanComparisonService;
import ru.urfu.student.credit.service.LoanService;
import ru.urfu.student.credit.service.OfferService;
import ru.urfu.student.credit.storage.OfferStorageService;
import ru.urfu.student.credit.ui.ConsoleMenu;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main() {
        OfferStorageService storage = new OfferStorageService(
                Path.of("data", "offers.json")
        );

        try (Scanner scanner = new Scanner(System.in)) {
            OfferService offerService = new OfferService(storage);
            ConsoleMenu menu = new ConsoleMenu(scanner, new LoanService(), offerService, new LoanComparisonService());
            menu.start();
        } catch (IOException e) {
            System.out.println("Не удалось загрузить данные: " + e.getMessage());
        }
    }
}
