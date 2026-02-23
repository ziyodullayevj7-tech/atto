package controller;

import dto.CardDto;
import dto.CardModel;
import service.CardService;

import java.util.List;

public class CardController {
    private final CardService service = new CardService();
    public String createCard(CardDto cardDto) {
        return service.createCard(cardDto);
    }

    public List<CardModel> showCards() {
        return service.showCardShortInfos();
    }

    public boolean cardExists(String cardNumber) {
        return service.cardExists(cardNumber);
    }
}
