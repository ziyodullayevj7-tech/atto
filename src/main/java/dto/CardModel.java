package dto;

public record CardModel(
        int cardCount,
        Long cardId,
        String expDate,
        String joinDate,
        Double balance
) {
}
