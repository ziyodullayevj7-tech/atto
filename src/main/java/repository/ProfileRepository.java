package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import entities.Profile;
import enums.GeneralStatus;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfileRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public ProfileRepository(){
        this.file = new File("src/main/resources/profiles.json");
        if (!file.exists()){
            try {
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<Profile> profiles) {
        List<Profile> response = load();
        try {
            response.addAll(profiles);
            objectMapper.writeValue(file, response);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Profile> load(){
        try {
            List<Profile> profiles = objectMapper.readValue(file, new TypeReference<List<Profile>>(){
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

    public Long setChatId(String phoneNumber, Long chatId){
        List<Profile> profiles = load();
        Profile profile = profiles
                .stream()
                .filter(p -> p.getPhone().equals(phoneNumber))
                .findFirst()
                .orElse(null);
        Long profileId = null;
        if (profile != null){
            profile.setChatId(chatId);
            profileId = profile.getId();
        }

        profiles.removeIf(p -> p.getPhone().equals(phoneNumber));
        clear();
        profiles.add(profile);
        save(profiles);
        return profileId;
    }

    public void updateStatusByPhone(String phone) {
        List<Profile> profiles = load();
        Profile profile = profiles
                .stream()
                .filter(p -> p.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
        if (profile != null){
            profile.setStatus(GeneralStatus.ACTIVE);
            profiles.removeIf(p -> p.getPhone().equals(phone));
            profiles.add(profile);
            clear();
            save(profiles);
        }else{
            System.out.println("No profile with this found in ProfileRepostory updateStatusByPhone method");
        }
    }
}
