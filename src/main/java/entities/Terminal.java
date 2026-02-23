package entities;

import enums.Address;
import enums.GeneralStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Terminal extends BaseEntity{
    //code,address,status,visible,created_date
    private String code;
    private GeneralStatus status;
    private Address address;
    private Profile creator;
}
