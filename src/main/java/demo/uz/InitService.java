package demo.uz;

import java.time.LocalDateTime;

public class InitService {

    public void initAdmin(String login){
        ProfileRepository profileRepository = new ProfileRepository();
        Profile profile = profileRepository.getByLogin(login);
        if (profile==null){
            Profile admin = new Profile();
            admin.setName(" Ozodbek");
            admin.setSurname("Dehqonboyev");
            admin.setLogin(login);
            admin.setPassword(MD5Utill.MD5hash("ozodbek0019"));
            admin.setPhone("998953190017");
            admin.setStatus(ProfileStatus.ACTIVE);
            admin.setRole(ProfileRole.ADMIN);
            admin.setCreatedData(LocalDateTime.now());

            profileRepository.created(admin);
        }

    }
}
