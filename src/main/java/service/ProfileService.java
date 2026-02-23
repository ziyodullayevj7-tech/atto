package service;

import dto.ProfileDto;
import dto.ProfileRoleDto;
import entities.Profile;
import enums.GeneralStatus;
import enums.Role;
import repository.ProfileRepository;
import utils.IdUtil;

import java.util.List;

public class ProfileService {
    private final ProfileRepository repository = new ProfileRepository();
    private final IdUtil idUtil = new IdUtil();
    private final ProfileRoleService profileRoleService = new ProfileRoleService();

    public String register(ProfileDto profileDto) {
        Profile profile = new Profile();
        profile.setId(idUtil.profileIdGenerator());
        profile.setName(profileDto.name());
        profile.setSurname(profileDto.surname());
        profile.setPhone(profileDto.phone());
        profile.setPassword(profileDto.password());
        profile.setStatus(GeneralStatus.BLOCKED);
        profile.setCreatedDateTime();


        repository.save(List.of(profile));
        profileRoleService.register(new ProfileRoleDto(profile, Role.USER));
        return "Successfully registered";
    }

    public Long setChatId(String phone, Long chatId) {
        return repository.setChatId(phone, chatId);
    }
}
