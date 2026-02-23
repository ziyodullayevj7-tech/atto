package service;

import dto.CardOwnerModel;
import dto.CardUserDto;
import dto.CardUserModel;
import dto.CardUserShortInfo;
import entities.Card;
import entities.CardUser;
import entities.Profile;
import enums.GeneralStatus;
import repository.CardUserRepository;

import java.util.List;

public class CardUserService {
    private final CardUserRepository repository = new CardUserRepository();
    private final CardService cardService = new CardService();

    public String orderCard(CardUserDto cardUserDto) {
        CardUser cardUser = new CardUser();
        cardUser.setGeneralStatus(GeneralStatus.BLOCKED);
        Long id = 1L;
        if (!repository.load().isEmpty()) {
            id = repository.load().getLast().getId() + 1;
        }
        cardUser.setId(id);
        Card card = cardService.cardBringerToOrder();
        if (card == null) {
            return "No available card";
        }
        card.setCardCount(1);
        card.setStatus(GeneralStatus.ACTIVE);
        cardUser.setCard(card);
        cardUser.setOwner(cardUserDto.profile());
        cardUser.setCreatedDateTime();
        repository.save(List.of(cardUser));
        return "Successfully ordered, please wait your card to be ready for pick-up";
    }

    public List<CardUserModel> confirmCard() {
        return repository.bringRequestedCards();
    }

    public String updateAfterConfirm(Long orderId) {
        boolean update = repository.updateAfterConfirm(orderId);
        if (update) {
            Long cardId = repository.bringProfileIdByOrderId(orderId);
            if (cardId == null) {
                return "Profile not found";
            } else {
                boolean remove = cardService.removeAfterConfirm(cardId);
                if (remove){
                    return "Successfully confirmed😊";
                }else{
                    return "Something went wrong";
                }
            }
        } else {
            return "Something went wrong";
        }
    }

    public void setNumAndExpDates(Long orderId, String cardNumber) {
        repository.setNumAndExpDates(orderId, cardNumber);
    }

    public boolean cardExists(String cardNumber) {
        return repository.cardExists(cardNumber);
    }

    public List<CardOwnerModel> cardListByProfile(Profile profile) {
        return repository.cardListByProifle(profile);
    }

    public boolean cardExistsByOwnerAndCardId(Long cardId) {
        return repository.cardExistsByOwnerAndCardId(cardId);
    }

    public String changeCardStatusById(Long cardId) {
        return repository.changeCardStatusById(cardId);
    }

    public String deleteById(Long id) {
        CardUser cardUser = repository.deleteById(id);
        if (cardUser == null){
            return "Something went wrong";
        }
        return "Successfully deleted😊";
    }

    public String refillByOwnerAndCardId(Long id, Double amount) {
        CardUser cardUser = repository.refillByOwnerAndCardId(id, amount);
        if (cardUser == null){
            return "Something went wrong";
        }
        return "Successfully refilled";
    }

    public Profile cardExistsByNumberAndPassword(String cardNumber, String cardPassword) {
        return repository.cardExistsByNumberAndPassword(cardNumber, cardPassword);
    }

    public boolean balanceCheckerByCardNUmber(String cardNumber, Double amount) {
        CardUser cardUser = repository.balanceChckerByCardNumbear(cardNumber, amount);
        if (cardUser != null){
            balanceUpdaterAfterTransaction(cardNumber, amount);
            return true;
        }
        return false;
    }

    private void balanceUpdaterAfterTransaction(String cardNumber, Double amount) {
        repository.balanceUpdaterAfterTransaction(cardNumber, amount);
    }

    public List<CardUserShortInfo> cardListWithShortInfo() {
        return repository.cardListWithShortInfo();
    }

    public String deleteByCardNumber(String cardNumber) {
        return repository.deleteByCardNumber(cardNumber);
    }

    public boolean balanceCheckByCardNumber(String cardNumber) {
        return repository.balanceCheckByCardNumber(cardNumber);
    }
}
