package demo.uz.utill;

import org.springframework.stereotype.Component;

@Component
public class MD5Utill {
    @Deprecated
    public static String MD5hash(String password){
        return new demo.uz.service.PasswordHasher().hash(password);
    }
}

