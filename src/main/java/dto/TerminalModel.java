package dto;

import enums.Address;
import enums.GeneralStatus;

public record TerminalModel(
        Long id,
        String code,
        GeneralStatus status,
        Address address,
        String createdDateTime
) {
}
