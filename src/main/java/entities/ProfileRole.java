package entities;

import enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileRole extends BaseEntity{
    private Profile profile;
    private Role role;
}
