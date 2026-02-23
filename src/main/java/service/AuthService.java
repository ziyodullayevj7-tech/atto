package service;

import dto.ProfileDto;
import dto.Verification;
import entities.Profile;
import repository.ProfileRepository;

import java.util.List;


public class AuthService {
    private final ProfileService profileService = new ProfileService();
    private final ProfileRepository profileRepository = new ProfileRepository();
    private final ProfileSmsService profileSmsService = new ProfileSmsService();
    private final ProfileRoleService profileRoleService = new ProfileRoleService();
    public String register(ProfileDto profileDto) {
        return profileService.register(profileDto);
    }

    public String verification(Verification verification) {
        List<Profile> profiles = profileRepository.load();
        Profile changing = profiles
                .stream()
                .filter(p -> p.getPhone().equals(verification.phone()))
                .findFirst()
                .orElse(null);
        if (changing != null) {
            Boolean checker = profileSmsService.checkCode(changing.getId(), verification.code());
            if (checker != null && checker){
//              changing.setStatus(Status.ACTIVE);
                profileRepository.updateStatusByPhone(changing.getPhone());
                profileRoleService.updateStatusAndChatIdByPhone(changing.getPhone(), changing.getChatId());
                return "Successfully verified😊";
            }else{
                return "Update your code";
            }
        }
        return null;
    }
}
