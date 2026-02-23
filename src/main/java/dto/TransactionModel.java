package dto;

import enums.Address;

public record TransactionModel (
        String cardNumber,
        String profileName,
        String profileSurname,
        String terminalCode,
        Address terminalAddress,
        Double amount,
        String transactionDate
){
}
