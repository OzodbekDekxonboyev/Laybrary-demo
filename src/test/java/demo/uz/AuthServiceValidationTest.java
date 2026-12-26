package demo.uz;

import demo.uz.dto.Profile;
import demo.uz.service.AuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceValidationTest {
    private final AuthService authService = new AuthService();

    @Test
    void validatesUzbekPhoneNumberFormat() {
        assertTrue(authService.isValidPhone("998901234567"));
        assertFalse(authService.isValidPhone("+998901234567"));
        assertFalse(authService.isValidPhone("99890123456a"));
        assertFalse(authService.isValidPhone(null));
    }

    @Test
    void rejectsShortPasswordsAndAcceptsValidStudentDetails() {
        Profile profile = new Profile();
        profile.setName("Ali");
        profile.setSurname("Valiyev");
        profile.setLogin("ali_123");
        profile.setPassword("long-password");
        profile.setPhone("998901234567");
        assertTrue(authService.isValide(profile));

        profile.setPassword("short");
        assertFalse(authService.isValide(profile));
    }
}