package dto;

import entities.Profile;
import enums.Role;

public record ProfileModel(
        Role role,
        Profile profile
) {
}
