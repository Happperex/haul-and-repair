package com.haulandrepair;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** In-memory users (reset when Tomcat restarts). Passwords are salted + hashed, never stored as text. */
public class UserStore {
    private record User(String name, byte[] salt, byte[] hash) {}

    private static final Map<String, User> USERS = new ConcurrentHashMap<>();
    private static final SecureRandom RNG = new SecureRandom();

    static { register("Demo Student", "demo@haulandrepair.com", "Demo1234"); } // remove before submitting

    private static byte[] hash(String pw, byte[] salt) {
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(new PBEKeySpec(pw.toCharArray(), salt, 120_000, 256)).getEncoded();
        } catch (GeneralSecurityException e) { throw new IllegalStateException(e); }
    }

    /** @return false if the email is already registered */
    public static boolean register(String name, String email, String password) {
        byte[] salt = new byte[16];
        RNG.nextBytes(salt);
        return USERS.putIfAbsent(email.toLowerCase(), new User(name, salt, hash(password, salt))) == null;
    }

    /** @return the user's name if the login is correct, otherwise null */
    public static String login(String email, String password) {
        User u = USERS.get(email.toLowerCase());
        if (u == null) { hash(password, new byte[16]); return null; } // same timing either way
        return MessageDigest.isEqual(u.hash(), hash(password, u.salt())) ? u.name() : null;
    }
}
