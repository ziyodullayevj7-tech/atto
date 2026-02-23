package service;

import entities.ProfileSms;
import enums.SmsStatus;
import repository.ProfileSmsRepository;

import java.time.LocalDateTime;
import java.util.List;

public class ProfileSmsService {
    private final ProfileSmsRepository repository = new ProfileSmsRepository();
    private final ProfileSmsRepository profileSmsRepository = new ProfileSmsRepository();
    public void save(ProfileSms profileSms) {
        repository.save(List.of(profileSms));
    }

    public Boolean checkCode(Long id, String code) {
        ProfileSms profileSms = profileSmsRepository.existCodeAndId(id, code);
        if (profileSms != null) {
            LocalDateTime expiryTime = LocalDateTime.parse(profileSms.getCreatedDateTime()).plusMinutes(2);
            if (LocalDateTime.now().isAfter(expiryTime)) {
                profileSms.setStatus(SmsStatus.EXPIRED);
                profileSmsRepository.updateByProfileId(id);
                save(profileSms);
                return false;
            } else {
                profileSms.setStatus(SmsStatus.DONE);
                profileSmsRepository.updateByProfileId(id);
                save(profileSms);
                return true;
            }
        }
        return false;
    }
}
