package com.iut.banque.test.cryptage;

import com.iut.banque.cryptage.PasswordHasher;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestsCryptage {

    @Test
    public void testValidPassword() {
        String password = "MonSuperMotDePasse123!";
        String hash = PasswordHasher.hashPassword(password);

        assertTrue(
                "Le mot de passe correct devrait être validé",
                PasswordHasher.verifyPassword(password, hash)
        );
    }

    @Test
    public void hashRandom() {
        String password = "clientpass1";
        String hash = PasswordHasher.hashPassword(password);
        System.out.println(hash);
        assertTrue(
                "Le mot de passe correct devrait être validé",
                PasswordHasher.verifyPassword(password, hash)
        );
    }

    @Test
    public void testInvalidPassword() {
        String password = "MotDePasseCorrect";
        String hash = PasswordHasher.hashPassword(password);

        assertFalse(
                "Un mot de passe incorrect ne devrait pas être validé",
                PasswordHasher.verifyPassword("MauvaisMotDePasse", hash)
        );
    }

}
