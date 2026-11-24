package demo.uz;

public class AuthService {

    public  void login(String login , String password){
        ProfileRepository profileRepository = new ProfileRepository();
        Profile profile =  profileRepository.getByLogin(login);

        if(profile==null){
            System.out.println("Login yoki Password xato !");
        }

        String hashcode = MD5Utill.MD5hash(password);
        if (!hashcode.equals(profile.getPassword())){
            System.out.println("Login yoki Password xato !");
        }

        if (!profile.getStatus().equals(ProfileStatus.ACTIVE)){
            System.out.println("Status mos emas !");
        }

        if (profile.getRole().equals(ProfileRole.STUDENT)){
            StudentController studentController = new StudentController();
            studentController.start();
        } else if (profile.getRole().equals(ProfileRole.ADMIN)) {
            AdminController adminController = new AdminController();
            adminController.start();
        }else {
            StuffController stuffController = new StuffController();
            stuffController.start();


        }

    }

}
