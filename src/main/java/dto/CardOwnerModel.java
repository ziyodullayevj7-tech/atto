package dto;

import enums.GeneralStatus;

public record CardOwnerModel (
        Long id,
        String cardNumber,
        Double balance,
        String password,
        String joinDate,
        String expDate,
        GeneralStatus status
){
}
