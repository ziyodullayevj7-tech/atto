package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import entities.ProfileSms;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfileSmsRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public ProfileSmsRepository(){
        this.file = new File("src/main/resources/profile_sms.json");
        if (!file.exists()){
            try {
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<ProfileSms> profiles) {
        List<ProfileSms> response = load();
        try {
            response.addAll(profiles);
            objectMapper.writeValue(file, response);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<ProfileSms> load(){
        try {
            List<ProfileSms> profiles = objectMapper.readValue(file, new TypeReference<List<ProfileSms>>(){
            });
            if (profiles.isEmpty()){
                return new ArrayList<>();
            }
            return profiles;
        }catch (IOException e){
            System.out.println("No profiles found");
        }
        return new ArrayList<>();
    }



    public void clear(){
        try {
            objectMapper.writeValue(file, new ArrayList<>());
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public ProfileSms existCodeAndId(Long profileId, String code) {
        List<ProfileSms> profileSms = load();
        return profileSms
                .stream()
                .filter(p -> p.getProfileId().equals(profileId) && p.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    public void updateByProfileId(Long id) {
        List<ProfileSms> profileSms = load();
        profileSms.removeIf(p -> p.getProfileId().equals(id));
        clear();
        save(profileSms);
    }
}
