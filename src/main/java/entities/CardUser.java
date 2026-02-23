package entities;

import enums.GeneralStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CardUser extends BaseEntity {
    private Profile owner;
    private Card card;
    private GeneralStatus generalStatus;
    private Long id;
}
