package dto;

import enums.GeneralStatus;

public record CardUserShortInfo(
        String cardNumber,
        String cardPassword,
        String createdDateTime,
        Double balance,
        GeneralStatus status
) {
}
