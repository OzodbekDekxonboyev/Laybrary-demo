package demo.uz.service;

import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class InitService {
    @Autowired
    private  ProfileRepository profileRepository ;
    @Autowired
    private PasswordHasher passwordHasher;

    public void initAdminFromEnvironment() {
        String login = System.getenv("INIT_ADMIN_LOGIN");
        String password = System.getenv("INIT_ADMIN_PASSWORD");
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            System.out.println("Adminni birinchi marta yaratish uchun INIT_ADMIN_LOGIN va INIT_ADMIN_PASSWORD muhit o'zgaruvchilarini belgilang.");
            return;
        }
        String phone = environment("INIT_ADMIN_PHONE", "998000000000");
        if (login.trim().length() < 4 || login.trim().length() > 25 || password.length() < 8
                || !phone.matches("998[0-9]{9}")) {
            System.out.println("Dastlabki admin sozlamalari noto'g'ri: login 4-25, parol kamida 8 belgi, telefon 998XXXXXXXXX bo'lishi kerak.");
            return;
        }
        login = login.trim();
        if (profileRepository.getByLogin(login) != null) {
            return;
        }
        Profile admin = new Profile();
        admin.setName(environment("INIT_ADMIN_NAME", "Admin"));
        admin.setSurname(environment("INIT_ADMIN_SURNAME", "Kutubxona"));
        admin.setLogin(login);
        admin.setPassword(passwordHasher.hash(password));
        admin.setPhone(phone);
        admin.setStatus(ProfileStatus.ACTIVE);
        admin.setRole(ProfileRole.ADMIN);
        admin.setCreatedData(LocalDateTime.now());
        profileRepository.created(admin);
        System.out.println("Dastlabki administrator hisobi yaratildi.");
    }

    private String environment(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }

    public void setProfileRepository(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }
}
