package dto;

import entities.Profile;
import enums.Role;

public record ProfileRoleDto (
        Profile profile,
        Role role
){
}
