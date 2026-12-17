package demo.uz.service;

import demo.uz.controller.AdminController;
import demo.uz.controller.StaffController;
import demo.uz.controller.StudentController;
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
public class AuthService {
    @Autowired
    private StudentController studentController;
    @Autowired
    private AdminController adminController ;
    @Autowired
    private StaffController staffController ;
    @Autowired
    private ProfileRepository profileRepository;

    public void setStudentController(StudentController studentController) {
        this.studentController = studentController;
    }

    public  void login(String login , String password){
        Profile profile =  profileRepository.getByLogin(login);

        if(profile==null){
            System.out.println("Login yoki Password xato !");
            return;
        }

        String hashcode = MD5Utill.MD5hash(password);
        if (!hashcode.equals(profile.getPassword())){
            System.out.println("Login yoki Password xato !");
            return;
        }

        if (!profile.getStatus().equals(ProfileStatus.ACTIVE)){
            System.out.println("Status mos emas !");
            return;
        }

        if (profile.getRole().equals(ProfileRole.STUDENT)){
            studentController.start();
        } else if (profile.getRole().equals(ProfileRole.ADMIN)) {
            adminController.start();
        }else {
            staffController.start();
        }

    }

    public void registration(Profile profile) {

        Profile  profile1 = profileRepository.getByLogin(profile.getLogin());


        if (!isValide(profile)){
            return;
        }
        if (profile1 !=null){
            System.out.println("Bunday login bor Iltimos boshqa kiriting ");
            return;
        }
        profile.setCreatedData(LocalDateTime.now());
        profile.setStatus(ProfileStatus.ACTIVE);
        profile.setRole(ProfileRole.STUDENT);
        profile.setPassword(MD5Utill.MD5hash(profile.getPassword()));
        int effectedrows = profileRepository.created(profile);
        if (effectedrows==1){
            System.out.println("Registratsiya muofaqiyatli amalga oshirildi ");
        }


    }

    public boolean  isValide(Profile profile){
        if (profile.getName()==null || profile.getName().isBlank()||profile.getName().length()<2){
            System.out.println("Name is wrong ");
            return false;
        }
        if (profile.getSurname()==null || profile.getSurname().isBlank() || profile.getSurname().length()<2){
            System.out.println("Surname is wrong ");
            return false;
        }
        if (profile.getLogin()==null||profile.getLogin().isBlank() || profile.getLogin().length()<4){
            System.out.println("Login is wrong ");
            return false;
        }
        if (profile.getPassword()==null || profile.getPassword().isBlank() || profile.getPassword().length()<5){
            System.out.println("Password is wrong ");
            return false;
        }
        if (profile.getPhone()==null || profile.getPhone().isBlank() || profile.getPhone().length()!=12||!profile.getPhone().startsWith("998")||!isValidPhone(profile.getPhone())){
            System.out.println("Phone is wrong ");
            return false;
        }
        return true;
    }

    public boolean isValidPhone(String  input ){
        char []  arr = input.toCharArray();
        for(char c : arr){
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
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
