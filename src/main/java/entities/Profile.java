package entities;

import enums.GeneralStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Profile extends BaseEntity{
    private String name;
    private String surname;
    private String phone;
    private String password;
    private GeneralStatus status;
    private Long chatId;
    //name,surname,phone unique,pswd,created_date,visible,status,role
}
