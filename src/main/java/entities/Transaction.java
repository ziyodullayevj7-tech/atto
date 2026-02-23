package entities;

import enums.Address;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Transaction extends BaseEntity {
    private Profile profile;
    private String cardNumber;
    private Double amount;
    private String terminalCode;
    private Address address;

    public String getDate(){
        LocalDateTime localDateTime = LocalDateTime.parse(getCreatedDateTime());
        return String.valueOf(localDateTime.getDayOfMonth());
    }
}