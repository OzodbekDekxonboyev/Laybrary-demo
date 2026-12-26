package demo.uz;

import demo.uz.service.PasswordHasher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordHasherTest {
    private final PasswordHasher passwordHasher = new PasswordHasher();

    @Test
    void hashesUseRandomSaltAndVerifyOnlyTheCorrectPassword() {
        String first = passwordHasher.hash("secure-password");
        String second = passwordHasher.hash("secure-password");

        assertNotEquals(first, second);
        assertTrue(passwordHasher.matches("secure-password", first));
        assertFalse(passwordHasher.matches("incorrect-password", first));
        assertFalse(passwordHasher.needsUpgrade(first));
    }

    @Test
    void acceptsLegacyMd5ForOneTimePasswordUpgrade() {
        String legacyHash = "5f4dcc3b5aa765d61d8327deb882cf99";

        assertTrue(passwordHasher.matches("password", legacyHash));
        assertTrue(passwordHasher.needsUpgrade(legacyHash));
        assertFalse(passwordHasher.matches("not-password", legacyHash));
    }

    @Test
    void rejectsMalformedEncodedHashes() {
        assertFalse(passwordHasher.matches("password", "pbkdf2$invalid"));
        assertFalse(passwordHasher.matches("password", null));
    }
}