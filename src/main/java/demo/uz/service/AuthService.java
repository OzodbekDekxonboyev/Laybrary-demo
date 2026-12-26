package demo.uz.service;

import demo.uz.controller.AdminController;
import demo.uz.controller.StaffController;
import demo.uz.controller.StudentController;
import demo.uz.dto.Profile;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class AuthService {
    @Autowired
    private StudentController studentController;
    @Autowired
    private AdminController adminController ;
    @Autowired
    private StaffController staffController ;
    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private PasswordHasher passwordHasher;

    public void setStudentController(StudentController studentController) {
        this.studentController = studentController;
    }

    public void login(String login, String password){
        Profile profile =  profileRepository.getByLogin(login);
        if (profile == null || !passwordHasher.matches(password, profile.getPassword())) {
            System.out.println("Login yoki parol noto'g'ri.");
            return;
        }
        if (profile.getStatus() != ProfileStatus.ACTIVE){
            System.out.println("Hisob bloklangan. Administrator yoki xodimga murojaat qiling.");
            return;
        }
        if (passwordHasher.needsUpgrade(profile.getPassword())) {
            profileRepository.updatePassword(profile.getId(), passwordHasher.hash(password));
        }
        if (profile.getRole() == ProfileRole.STUDENT) {
            studentController.start(profile);
        } else if (profile.getRole() == ProfileRole.ADMIN) {
            adminController.start(profile);
        } else if (profile.getRole() == ProfileRole.STAFF) {
            staffController.start(profile);
        }
    }

    public boolean registration(Profile profile) {
        if (!isValide(profile)) {
            return false;
        }
        if (profileRepository.getByLogin(profile.getLogin()) != null) {
            System.out.println("Bu login allaqachon ishlatilgan.");
            return false;
        }
        profile.setCreatedData(LocalDateTime.now());
        profile.setStatus(ProfileStatus.ACTIVE);
        profile.setRole(ProfileRole.STUDENT);
        profile.setPassword(passwordHasher.hash(profile.getPassword()));
        try {
            boolean created = profileRepository.created(profile) == 1;
            System.out.println(created ? "Ro'yxatdan o'tish muvaffaqiyatli." : "Profil yaratilmadi.");
            return created;
        } catch (DataIntegrityViolationException e) {
            System.out.println("Login allaqachon ishlatilgan yoki profil ma'lumotlari bazaga mos emas.");
            return false;
        }
    }

    public boolean createStaff(Profile actor, Profile staff) {
        if (actor == null || actor.getRole() != ProfileRole.ADMIN) {
            System.out.println("Xodim hisobini faqat administrator yaratishi mumkin.");
            return false;
        }
        if (!isValide(staff)) {
            return false;
        }
        if (profileRepository.getByLogin(staff.getLogin()) != null) {
            System.out.println("Bu login allaqachon ishlatilgan.");
            return false;
        }
        staff.setCreatedData(LocalDateTime.now());
        staff.setStatus(ProfileStatus.ACTIVE);
        staff.setRole(ProfileRole.STAFF);
        staff.setPassword(passwordHasher.hash(staff.getPassword()));
        try {
            boolean created = profileRepository.created(staff) == 1;
            System.out.println(created ? "Xodim hisobi yaratildi." : "Xodim hisobi yaratilmadi.");
            return created;
        } catch (DataIntegrityViolationException e) {
            System.out.println("Login allaqachon ishlatilgan yoki profil ma'lumotlari bazaga mos emas.");
            return false;
        }
    }

    public boolean isValide(Profile profile){
        if (profile == null || !validLength(profile.getName(), 2, 25)
                || !validLength(profile.getSurname(), 2, 25)
                || !validLength(profile.getLogin(), 4, 25)
                || profile.getPassword() == null || profile.getPassword().length() < 8
                || profile.getPassword().length() > 256 || !isValidPhone(profile.getPhone())) {
            System.out.println("Ma'lumotlar noto'g'ri: ism/familiya 2-25, login 4-25 belgi, parol kamida 8 belgi, telefon 998XXXXXXXXX bo'lishi kerak.");
            return false;
        }
        return true;
    }

    private boolean validLength(String value, int min, int max) {
        return value != null && value.trim().length() >= min && value.trim().length() <= max;
    }

    public boolean isValidPhone(String input) {
        return input != null && input.matches("998[0-9]{9}");
    }

    public void setProfileRepository(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public void setStaffController(StaffController staffController) {
        this.staffController = staffController;
    }

    public void setAdminController(AdminController adminController) {
        this.adminController = adminController;
    }

}
