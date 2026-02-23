package ui;

import controller.CardUserController;
import dto.CardOwnerModel;
import entities.Profile;
import utils.ScannerUtil;

import java.util.List;

public class UserUi {
    private final CardUserController cardUserController = new CardUserController();

    public void run(Profile profile) {
        while (true) {
            switch (menu()) {
                case 1 -> orderCard(profile);
                case 2 -> cardList(profile);
                case 3 -> changeCardStatus(profile);
                case 4 -> deleteCard(profile);
                case 5 -> refillCard(profile);
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void refillCard(Profile profile) {
        cardList(profile);
        System.out.print("Enter the id: ");
        Long id = ScannerUtil.SCANNER_NUM.nextLong();
        System.out.println(existsByOwnerAndCardId(id, "Enter the amount: "));
        Double amount = ScannerUtil.SCANNER_NUM.nextDouble();
        String refill = cardUserController.refillByOwnerAndCardId(id, amount);
        System.out.println(refill);
    }

    private void deleteCard(Profile profile) {
        cardList(profile);
        System.out.print("Enter the id: ");
        Long id = ScannerUtil.SCANNER_NUM.nextLong();
        existsByOwnerAndCardId(id, "Are you sure you want to delete this card: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        responseChecker(response, cardUserController.deleteById(id));
    }

    private void changeCardStatus(Profile profile) {
        cardList(profile);
        System.out.print("Enter id: ");
        Long id = ScannerUtil.SCANNER_NUM.nextLong();
        existsByOwnerAndCardId(id, "Are you sure you want to change it's status: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        responseChecker(response, cardUserController.changeCardStatusById(id));
    }

    private void cardList(Profile profile) {
        List<CardOwnerModel> models = cardUserController.cardListByProfile(profile);
        if (models.isEmpty()) {
            System.out.println("You don't have any cards yet");
            return;
        }
        models.forEach(System.out::println);
    }

    private void orderCard(Profile profile) {
        System.out.print("Are you sure you want to order a card: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        responseChecker(response, cardUserController.orderCard(profile));
    }

    private int menu() {
        System.out.println("1.Order card");
        System.out.println("2.Card list");
        System.out.println("3.Card change status");
        System.out.println("4.Delete card");
        System.out.println("5.Refill card");
        System.out.println("6.Transaction history");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }

    private String existsByOwnerAndCardId(Long id, String nextPart) {
        if (!cardUserController.cardExistsByOwnerAndCardId(id)){
            return "Card not found";
        }
        return nextPart;
    }

    private void responseChecker(String response, String result) {
        if (!response.trim().equalsIgnoreCase("yes")) {
            System.out.println("Something went wrong");
            return;
        }
        System.out.println(result);
    }
}
