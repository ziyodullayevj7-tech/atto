package controller;

import dto.CardOwnerModel;
import dto.CardUserDto;
import dto.CardUserModel;
import dto.CardUserShortInfo;
import entities.CardUser;
import entities.Profile;
import service.CardUserService;

import java.util.List;

public class CardUserController {
    private final CardUserService service = new CardUserService();

    public String  orderCard(Profile profile) {
        return service.orderCard(new CardUserDto(profile));
    }

    public List<CardUserModel> confirmCard() {
        return service.confirmCard();
    }

    public String updateAfterConfirm(Long orderId) {
        return service.updateAfterConfirm(orderId);
    }

    public void setNumAndExpDates(Long orderId, String cardNumber) {
        service.setNumAndExpDates(orderId, cardNumber);
    }

    public boolean cardExists(String cardNumber) {
        return service.cardExists(cardNumber);
    }

    public List<CardOwnerModel> cardListByProfile(Profile profile) {
        return service.cardListByProfile(profile);
    }

    public boolean cardExistsByOwnerAndCardId(Long cardId) {
        return service.cardExistsByOwnerAndCardId(cardId);
    }

    public String changeCardStatusById(Long cardId) {
        return service.changeCardStatusById(cardId);
    }

    public String deleteById(Long id) {
        return service.deleteById(id);
    }

    public String refillByOwnerAndCardId(Long id, Double amount) {
        return service.refillByOwnerAndCardId(id, amount);
    }

    public Profile cardExistsByNumberAndPassword(String cardNumber, String cardPassword) {
        return service.cardExistsByNumberAndPassword(cardNumber, cardPassword);
    }

    public List<CardUserShortInfo> cardListWithShortInfo() {
        return service.cardListWithShortInfo();
    }

    public String deleteByCardNumber(String cardNumber) {
        return service.deleteByCardNumber(cardNumber);
    }

    public boolean balanceCheckByCardNumber(String cardNumber) {
        return service.balanceCheckByCardNumber(cardNumber);
    }
}
