package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.CardOwnerModel;
import dto.CardUserModel;
import dto.CardUserShortInfo;
import entities.CardUser;
import entities.Profile;
import enums.GeneralStatus;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CardUserRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public CardUserRepository() {
        this.file = new File("src/main/resources/card_users.json");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<CardUser> cardUsers) {
        List<CardUser> response = load();
        try {
            response.addAll(cardUsers);
            objectMapper.writeValue(file, response);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CardUser> load() {
        try {
            List<CardUser> cardUsers = objectMapper.readValue(file, new TypeReference<List<CardUser>>() {
            });
            if (cardUsers.isEmpty()) {
                return new ArrayList<>();
            }
            return cardUsers;
        } catch (IOException e) {
            System.out.println("No cardUsers found");
        }
        return new ArrayList<>();
    }


    public void clear() {
        try {
            objectMapper.writeValue(file, new ArrayList<>());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CardUserModel> bringRequestedCards() {
        return load()
                .stream()
                .filter(cardUser -> cardUser.getGeneralStatus().equals(GeneralStatus.BLOCKED))
                .map(cardUser -> new CardUserModel(cardUser.getId(), cardUser.getOwner().getId(), cardUser.getCreatedDateTime()))
                .toList();
    }

    public boolean updateAfterConfirm(Long orderId) {
        List<CardUser> cardUsers = load();
        CardUser cardUser = cardUsers
                .stream()
                .filter(c -> c.getId().equals(orderId))
                .findFirst()
                .orElse(null);
        if (cardUser != null) {
            cardUser.setGeneralStatus(GeneralStatus.ACTIVE);
            cardUsers.removeIf(c -> c.getId().equals(orderId));
            cardUsers.add(cardUser);
            clear();
            save(cardUsers);
            return true;
        }
        return false;
    }

    public Long bringProfileIdByOrderId(Long orderId) {
        return load()
                .stream()
                .filter(cardUser -> cardUser.getId().equals(orderId))
                .map(cardUser -> cardUser.getCard().getId())
                .findFirst().orElse(null);
    }

    public void setNumAndExpDates(Long orderId, String cardNumber) {
        List<CardUser> cardUsers = load();
        CardUser cardUser = cardUsers
                .stream()
                .filter(c -> c.getId().equals(orderId))
                .findFirst()
                .orElse(null);

        if (cardUser != null){
            cardUser.getCard().setJoinDate(joinedDateCreator());
            cardUser.getCard().setExpDate(expiredDateCreater());
            cardUser.getCard().setCardNumber(3700 + cardNumber);
            cardUsers.removeIf(c ->  c.getId().equals(orderId));
            cardUsers.add(cardUser);
            clear();
            save(cardUsers);
        }
    }

    public String joinedDateCreator(){
        LocalDate now = LocalDate.now();
        int month = now.getMonth().getValue();
        int year = now.getYear() % 100;
        return month + "/" + year;
    }

    public String expiredDateCreater() {
        LocalDate now = LocalDate.now().plusYears(6);
        int month = now.getMonth().getValue();
        int year = now.getYear() % 100;
        return month + "/" + year;
    }

    public boolean cardExists(String cardNumber) {
        CardUser cardUser = (load()
                .stream()
                .filter(c -> c.getCard().getCardNumber().equals("3700" + cardNumber) || c.getCard().getCardNumber().equals(cardNumber))
                .findAny()
                .orElse(null));
        if (cardUser != null){
            return false;
        }else{
            return true;
        }
    }

    public List<CardOwnerModel> cardListByProifle(Profile profile) {
        List<CardOwnerModel> cardUsers = load()
                .stream()
                .filter(c -> c.getOwner().getId().equals(profile.getId()))
                .map(cardUser -> new CardOwnerModel(cardUser.getId(), cardUser.getCard().getCardNumber(), cardUser.getCard().getBalance(), cardUser.getCard().getPassword(), cardUser.getCard().getJoinDate(), cardUser.getCard().getExpDate(), cardUser.getCard().getStatus()))
                .toList();
        return cardUsers;
    }

    public boolean cardExistsByOwnerAndCardId(Long cardId) {
        CardUser cardUser = load()
                .stream()
                .filter(c -> c.getId().equals(cardId))
                .findAny()
                .orElse(null);
        if (cardUser == null){
            return false;
        }
        return true;
    }

    public String changeCardStatusById(Long id) {
        List<CardUser> cardUsers = load();
        CardUser cardUser = cardUsers
                .stream()
                .filter(c -> c.getId().equals(id))
                .findAny()
                .orElse(null);
        if (cardUser == null){
            return null;
        }
        cardUser.getCard().setStatus(GeneralStatus.FROZEN);
        cardUsers.removeIf(c -> c.getId().equals(id));
        cardUsers.add(cardUser);
        clear();
        save(cardUsers);
        return "Successfully changed😊";
    }

    public CardUser deleteById(Long id) {
        List<CardUser> cardUsers = load();
        CardUser cardUser = cardUsers
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
        cardUsers.removeIf(c -> c.getId().equals(id));
        clear();
        save(cardUsers);
       return cardUser;
    }

    public CardUser refillByOwnerAndCardId(Long id, Double amount) {
        List<CardUser> cardUsers = load();
        CardUser cardUser = cardUsers
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (cardUser != null){
            cardUser.getCard().setBalance(cardUser.getCard().getBalance() + amount);
            cardUsers.removeIf(c -> c.getId().equals(id));
            cardUsers.add(cardUser);
            clear();
            save(cardUsers);
            return cardUser;
        }
        return null;
    }

    public Profile cardExistsByNumberAndPassword(String cardNumber, String cardPassword) {
        return load()
                .stream()
                .filter(cardUser -> cardUser.getCard().getCardNumber().equals(cardNumber) && cardUser.getCard().getPassword().equals(cardPassword))
                .map(CardUser::getOwner)
                .findAny()
                .orElse(null);
    }

    public CardUser balanceChckerByCardNumbear(String cardNumber, Double amount) {
        return load()
                .stream()
                .filter(cardUser -> cardUser.getCard().getCardNumber().equals(cardNumber) && cardUser.getCard().getBalance() >= amount)
                .findFirst()
                .orElse(null);
    }

    public void balanceUpdaterAfterTransaction(String cardNumber, Double amount) {
        List<CardUser> cardUsers = load();
        cardUsers
                .stream()
                .filter(cu -> cu.getCard().getCardNumber().equals(cardNumber))
                .findFirst()
                .ifPresent(cu -> {
                    cu.getCard().setBalance(cu.getCard().getBalance() - amount);
                    cardUsers.removeIf(c -> c.getCard().getCardNumber().equals(cardNumber));
                    cardUsers.add(cu);
                    clear();
                    save(cardUsers);
                });
    }

    public List<CardUserShortInfo> cardListWithShortInfo() {
        return load()
                .stream()
                .map(cardUser -> new CardUserShortInfo(cardUser.getCard().getCardNumber(), cardUser.getCard().getPassword(), cardUser.getCreatedDateTime(), cardUser.getCard().getBalance(), cardUser.getGeneralStatus()))
                .toList();
    }

    public String deleteByCardNumber(String cardNumber) {
        List<CardUser> cardUsers = load();
        cardUsers.removeIf(cardUser -> cardUser.getCard().getCardNumber().equals(cardNumber));
        clear();
        save(cardUsers);
        return "Successfully deleted😊";
    }

    public boolean balanceCheckByCardNumber(String cardNumber) {
        CardUser cardUser = load()
                .stream()
                .filter(cu -> cu.getCard().getCardNumber().equals(cardNumber))
                .findFirst()
                .orElse(null);
        if (cardUser != null){
            return !(cardUser.getCard().getBalance() > 0);
        }
        return false;
    }
}
