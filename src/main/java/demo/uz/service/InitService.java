package demo.uz.service;

import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import demo.uz.utill.MD5Utill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class InitService {
    @Autowired
    private  ProfileRepository profileRepository ;

    public void initAdmin(String login){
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

    public void initTestStudent(String login){
        ProfileRepository profileRepository = new ProfileRepository();
        Profile profile = profileRepository.getByLogin(login);
        if (profile==null){
            Profile student = new Profile();
            student.setName(" odilbek");
            student.setSurname("dehqonboyev");
            student.setLogin(login);
            student.setPassword(MD5Utill.MD5hash("ozodbek0017"));
            student.setPhone("998953190017");
            student.setStatus(ProfileStatus.ACTIVE);
            student.setRole(ProfileRole.STUDENT);
            student.setCreatedData(LocalDateTime.now());

            profileRepository.created(student);
        }

    }

    public void initTestStuff(String login){
        ProfileRepository profileRepository = new ProfileRepository();
        Profile profile = profileRepository.getByLogin(login);
        if (profile==null){
            Profile student = new Profile();
            student.setName(" salomatxon");
            student.setSurname("dehqonboyeva");
            student.setLogin(login);
            student.setPassword(MD5Utill.MD5hash("ozodbek0018"));
            student.setPhone("998953190017");
            student.setStatus(ProfileStatus.ACTIVE);
            student.setRole(ProfileRole.STAFF);
            student.setCreatedData(LocalDateTime.now());

            profileRepository.created(student);
        }

    }

    public void setProfileRepository(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }
}
