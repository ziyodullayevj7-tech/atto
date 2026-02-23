package entities;

import enums.GeneralStatus;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Card extends BaseEntity{
    private Integer cardCount;
    private String CardNumber;
    private String joinDate;
    private String expDate;
    private GeneralStatus status;
    private double balance;
    private String password;
    private Long profileId;
}