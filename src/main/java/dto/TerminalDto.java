package dto;

import entities.Profile;
import enums.Address;

public record TerminalDto (
        Profile creator,
        String code,
        Address address
){
}
