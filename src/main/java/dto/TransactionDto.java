package dto;

import entities.Profile;
import enums.Address;

public record TransactionDto(
        Profile profile,
        String cardNumber,
        String terminalCode,
        Address address
) {
}
