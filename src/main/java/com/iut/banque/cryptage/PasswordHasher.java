package com.iut.banque.cryptage;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {

    // Hache un mot de passe avec un coût de 12 (sécurité correcte)
    public static String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // Vérifie si le mot de passe correspond au hash stocké
    public static boolean verifyPassword(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }
}
