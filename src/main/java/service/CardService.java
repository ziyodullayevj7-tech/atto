package service;

import dto.CardDto;
import dto.CardModel;
import entities.Card;
import enums.GeneralStatus;
import repository.CardRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class CardService {
    private final Random random = new Random();
    private CardRepository repository = new CardRepository();
    public String createCard(CardDto cardModel) {
        Card card = new Card();
        card.setJoinDate("");
        card.setExpDate("");
        card.setBalance(0.0);
        card.setCardCount(cardModel.cardCount());
        Long cardId = 1L;
        if (!repository.load().isEmpty()){
            cardId = repository.load().getLast().getId() + 1;
        }
        card.setId(cardId);
        card.setPassword("0000");
        card.setStatus(GeneralStatus.BLOCKED);
        card.setProfileId(cardModel.profileId());
        card.setCreatedDateTime();
        /*
        int firstFour = 3700;
        int secondFour = random.nextInt(1000, 9999);
        int thirdFour = random.nextInt(1000, 9999);
        int fourthFour = random.nextInt(1000, 9999);
        String firstNumbers = String.valueOf(firstFour);
        String secondNumbers = String.valueOf(secondFour);
        String thirdNumbers = String.valueOf(thirdFour);
        String fourthNumbers = String.valueOf(fourthFour);
        String cardNumber = firstNumbers + secondNumbers + thirdNumbers + fourthNumbers;
         */
        card.setCardNumber("XXXX");

        repository.save(List.of(card));
        return "Card successfully created😊";
    }

    public String expiredDateCreater() {
        LocalDate now = LocalDate.now().plusYears(6);
        int month = now.getMonth().getValue();
        int year = now.getYear() % 100;
        return month + "/" + year;
    }

    public List<CardModel> showCardShortInfos() {
        return repository.showCardShortInfos();
    }

    public String joinedDateCreator(){
        LocalDate now = LocalDate.now();
        int month = now.getMonth().getValue();
        int year = now.getYear() % 100;
        return month + "/" + year;
    }

    public boolean cardExists(String cardNumber) {
        return repository.cardExists(cardNumber);
    }

    public Card cardBringerToOrder() {
        return repository.cardBringerToOrder();
    }

    public boolean removeAfterConfirm(Long cardId) {
        return repository.removeAfterConfirm(cardId);
    }
}
