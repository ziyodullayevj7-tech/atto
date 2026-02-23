package service;

import dto.ProfileModel;
import dto.ProfileRoleDto;
import entities.ProfileRole;
import enums.GeneralStatus;
import repository.ProfileRoleRepository;
import utils.IdUtil;

import java.util.List;

public class ProfileRoleService {
    private final ProfileRoleRepository repository = new ProfileRoleRepository();
    private final IdUtil idUtil = new IdUtil();

    public void register(ProfileRoleDto profileRoleDto) {
        ProfileRole profileRole = new ProfileRole();
        profileRole.setProfile(profileRoleDto.profile());
        profileRole.setRole(profileRoleDto.role());
        profileRole.setId(idUtil.profileRoleIdGenerator());
        profileRole.setCreatedDateTime();
        repository.save(List.of(profileRole));
    }

    public void updateStatusAndChatIdByPhone(String phone, Long chatId) {
        repository.updateStatusAndChatIdByPhone(phone, chatId);
    }

    public ProfileModel login(String phone, String password) {
        ProfileRole profileRole = repository
                .load()
                .stream()
                .filter(pr -> pr.getProfile().getPhone().equals(phone) && pr.getProfile().getPassword().equals(password))
                .findFirst()
                .orElse(null);
        if (profileRole != null){
            if (profileRole.getProfile().getStatus().equals(GeneralStatus.ACTIVE)){
                return new ProfileModel(profileRole.getRole(), profileRole.getProfile());
            }
        }
        return null;
    }
}
