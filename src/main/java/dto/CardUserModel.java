package dto;

public record CardUserModel (
        Long cardUserId,
        Long cardId,
        String requestedDateTime
){
}
