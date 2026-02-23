package ui;

import controller.CardController;
import controller.CardUserController;
import dto.CardDto;
import dto.CardModel;
import dto.CardUserModel;
import dto.CardUserShortInfo;
import entities.Profile;
import utils.ScannerUtil;

import java.util.List;

public class CardUi {
    private final CardController controller = new CardController();
    private final CardUserController cardUserController = new CardUserController();

    public void run(Profile profile) {
        while (true) {
            switch (menu()) {
                case 1 -> addCard(profile.getId());
                case 2 -> confirmCard();
                case 3 -> deleteCard();
                case 4 -> showCards();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void confirmCard() {
        List<CardUserModel> models = cardUserController.confirmCard();
        if (models.isEmpty()){
            System.out.println("No orders so far");
            return;
        }
        models.forEach(System.out::println);
        System.out.print("Enter the id of the order: ");
        Long orderId = ScannerUtil.SCANNER_NUM.nextLong();
        String cardNumber = "";
        boolean exists = true;
        while (exists){
            System.out.print("Enter 12 digit numbers: ");
            cardNumber = ScannerUtil.SCANNER_STR.next();
            boolean isHas = cardUserController.cardExists(cardNumber);
            if (isHas){
                exists = false;
            }

        }
        cardUserController.setNumAndExpDates(orderId, cardNumber);
        String confirm = cardUserController.updateAfterConfirm(orderId);
        System.out.println(confirm);
    }


    private void deleteCard() {
        List<CardUserShortInfo> cardUsers = cardUserController.cardListWithShortInfo();
        cardUsers.forEach(System.out::println);
        System.out.print("Enter the number of the card: ");
        String cardNumber = ScannerUtil.SCANNER_STR.next();
        boolean cardExists = cardUserController.cardExists(cardNumber);
        if (!cardExists){
            System.out.println("Card not found");
            return;
        }
        boolean balanceChecker = cardUserController.balanceCheckByCardNumber(cardNumber);
        if (!balanceChecker){
            System.out.println("Sorry you can't delete this card because it still has some money");
            return;
        }
        String delete = cardUserController.deleteByCardNumber(cardNumber);
        System.out.println(delete);
    }

    private void showCards() {
        List<CardModel> cards = controller.showCards();
        cards.forEach(System.out::println);
    }

    private void addCard(Long profileId) {
        System.out.print("How many do you want to add: ");
        int count = ScannerUtil.SCANNER_NUM.nextInt();
        String response = controller.createCard(new CardDto(count, profileId));
        System.out.println(response);
    }

    /*
    String cardNumber = "";
        boolean exists = true;
        while (exists){
            System.out.print("Enter 12 digit numbers: ");
            cardNumber = ScannerUtil.SCANNER_STR.next();
            boolean isHas = controller.cardExists(cardNumber);
            if (!isHas){
                exists = false;
            }
        }
     */

    public int menu() {
        System.out.println("1. Add card");
        System.out.println("2. Confirm card");
        System.out.println("3. Delete card");
        System.out.println("4. Show cards");
        System.out.println("5. Edit card");
        System.out.println("0. Back");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }
}
