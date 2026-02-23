package utils;

import repository.ProfileRepository;
import repository.ProfileRoleRepository;
import repository.ProfileSmsRepository;


public class IdUtil {
    private final ProfileRepository profileRepository = new ProfileRepository();
    private final ProfileRoleRepository profileRoleRepository = new ProfileRoleRepository();
    private final ProfileSmsRepository profileSmsRepository = new ProfileSmsRepository();
    public Long profileIdGenerator(){
        Long id = 1L;
        if (!profileRepository.load().isEmpty()){
            id = profileRepository.load().getLast().getId() + 1;
        }
        return id;
    }
    public Long profileRoleIdGenerator(){
        Long id = 1L;
        if (!profileRoleRepository.load().isEmpty()){
            id = profileRoleRepository.load().getLast().getId() + 1;
        }
        return id;
    }

    public Long profileSmsIdGenerator(){
        Long id = 1L;
        if (!profileSmsRepository.load().isEmpty()){
            id = profileSmsRepository.load().getLast().getId() + 1;
        }
        return id;
    }
}
