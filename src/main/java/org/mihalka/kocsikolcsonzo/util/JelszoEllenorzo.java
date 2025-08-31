package org.mihalka.kocsikolcsonzo.util;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JelszoEllenorzo {

    // Ellenőrzi, hogy van-e számjegy
    private boolean hasDigit(String password) {
        return password.chars().anyMatch(Character::isDigit);
    }

    // Ellenőrzi, hogy van-e kisbetű
    private boolean hasLower(String password) {
        return password.chars().anyMatch(Character::isLowerCase);
    }

    // Ellenőrzi, hogy van-e nagybetű
    private boolean hasUpper(String password) {
        return password.chars().anyMatch(Character::isUpperCase);
    }

    // Ellenőrzi, hogy van-e speciális karakter
    private boolean hasSpecialChar(String password) {
        return password.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch));
    }

    /**
     * Jelszó validálás
     * @param password a vizsgált jelszó
     * @return hibák listája (üres, ha minden rendben)
     */
    public List<String> validatePassword(String password) {
        List<String> errors = new ArrayList<>();

        if (password == null || password.isBlank()) {
            errors.add("A jelszó nem lehet üres.");
            return errors;
        }

        if (password.length() < 8) {
            errors.add("A jelszónak legalább 8 karakter hosszúnak kell lennie.");
        }
        if (!hasLower(password)) {
            errors.add("A jelszónak tartalmaznia kell kisbetűt.");
        }
        if (!hasUpper(password)) {
            errors.add("A jelszónak tartalmaznia kell nagybetűt.");
        }
        if (!hasDigit(password)) {
            errors.add("A jelszónak tartalmaznia kell számokat.");
        }
        if (!hasSpecialChar(password)) {
            errors.add("A jelszónak tartalmaznia kell legalább egy speciális karaktert.");
        }

        return errors;
    }
}
