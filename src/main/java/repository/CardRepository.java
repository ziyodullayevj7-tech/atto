package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.CardModel;
import entities.Card;
import enums.GeneralStatus;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CardRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public CardRepository(){
        this.file = new File("src/main/resources/cards.json");
        if (!file.exists()){
            try {
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<Card> cards) {
        List<Card> response = load();
        try {
            response.addAll(cards);
            objectMapper.writeValue(file, response);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Card> load(){
        try {
            List<Card> cards = objectMapper.readValue(file, new TypeReference<List<Card>>(){
            });
            if (cards.isEmpty()){
                return new ArrayList<>();
            }
            return cards;
        }catch (IOException e){
            System.out.println("No cards found");
        }
        return new ArrayList<>();
    }



    public void clear(){
        try {
            objectMapper.writeValue(file, new ArrayList<>());
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<CardModel> showCardShortInfos() {
        if (!load().isEmpty()){
            return load()
                    .stream()
                    .map(card -> new CardModel(card.getCardCount(), card.getId(), card.getExpDate(), card.getJoinDate(), card.getBalance()))
                    .toList();
        }
        return new ArrayList<>();
    }

    public boolean cardExists(String cardNumber) {
        Card card = (load()
                .stream()
                .filter(c -> c.getCardNumber().equals("3700" + cardNumber))
                .findAny()
                .orElse(null));
        if (card != null){
            return false;
        }else{
            return true;
        }
    }

    public Card cardBringerToOrder() {
        return load()
                .stream()
                .filter(card ->  card.getStatus().equals(GeneralStatus.BLOCKED))
                .findAny()
                .orElse(null);
    }

    public boolean removeAfterConfirm(Long cardId) {
        List<Card> cards = load();
        Card card = cards
                .stream()
                .filter(c -> c.getId().equals(cardId))
                .findFirst()
                .orElse(null);
        if (card == null){
            return false;
        }
        card.setCardCount(card.getCardCount() - 1);
        cards.removeIf(c-> c.getId().equals(cardId));
        cards.add(card);
        clear();
        save(cards);
        return true;
    }
}
