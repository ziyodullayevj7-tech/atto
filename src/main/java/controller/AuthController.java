package controller;

import dto.ProfileDto;
import dto.ProfileModel;
import dto.Verification;
import service.AuthService;
import service.ProfileRoleService;

public class AuthController {
    private final AuthService service = new AuthService();
    private final ProfileRoleService profileRoleService = new ProfileRoleService();
    public String register(ProfileDto profileDto) {
        return service.register(profileDto);
    }

    public String verification(Verification verification) {
        return service.verification(verification);
    }


    public ProfileModel login(String phone, String password) {
        return profileRoleService.login(phone, password);
    }
}
