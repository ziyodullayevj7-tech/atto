package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import entities.ProfileRole;
import enums.GeneralStatus;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProfileRoleRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public ProfileRoleRepository(){
        this.file = new File("src/main/resources/profile_roles.json");
        if (!file.exists()){
            try {
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<ProfileRole> profiles) {
        List<ProfileRole> response = load();
        try {
            response.addAll(profiles);
            objectMapper.writeValue(file, response);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<ProfileRole> load(){
        try {
            List<ProfileRole> profiles = objectMapper.readValue(file, new TypeReference<List<ProfileRole>>(){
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

    public void updateStatusAndChatIdByPhone(String phone, Long chatId) {
        List<ProfileRole> profileRoles = load();
        ProfileRole profileRole = profileRoles
                .stream()
                .filter(pr -> pr.getProfile().getPhone().equals(phone))
                .findFirst()
                .orElse(null);
        if (profileRole != null){
            profileRole.getProfile().setChatId(chatId);
            profileRole.getProfile().setStatus(GeneralStatus.ACTIVE);
            profileRoles.removeIf(pr -> pr.getProfile().getPhone().equals(phone));
            profileRoles.add(profileRole);
            clear();
            save(profileRoles);
        }
    }
}
