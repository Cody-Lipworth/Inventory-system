package pat;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;

// TODO: Auto-generated Javadoc
/**
 * The Class PasswordSecurity.
 */
public class PasswordSecurity {

    /** The Constant SALT_LENGTH. */
    private static final int SALT_LENGTH = 16;

    /**
     * Encrypt.
     *
     * @param password the password
     * @return the string
     */
    public static String encrypt(String password) {
        // Generate random salt
        byte[] saltBytes = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(saltBytes);

        // Hash the password with the salt
        String salt = Base64.getEncoder().encodeToString(saltBytes);
        String hash = hashPassword(password, salt);

        // Store salt + hash together (split with :)
        return salt + ":" + hash;
    }

    /**
     * Decrypt.
     *
     * @param encryptedPassword the encrypted password
     * @return the string
     */
    public static String decrypt(String encryptedPassword) {
        // Hashing is one-way: decryption is not possible
        return "[ERROR] Passwords cannot be decrypted when securely hashed.";
    }

    /**
     * Checks if is encrypted.
     *
     * @param password the password
     * @return true, if is encrypted
     */
    public static boolean isEncrypted(String password) {
        // Check for format "salt:hash"
        return password.contains(":") && password.split(":").length == 2;
    }

    /**
     * Matches.
     *
     * @param enteredPassword the entered password
     * @param storedPassword the stored password
     * @return true, if successful
     */
    public static boolean matches(String enteredPassword, String storedPassword) {
        if (!isEncrypted(storedPassword)) return false;

        String[] parts = storedPassword.split(":");
        String salt = parts[0];
        String storedHash = parts[1];

        String enteredHash = hashPassword(enteredPassword, salt);

        return storedHash.equals(enteredHash);
    }

    /**
     * Hash password.
     *
     * @param password the password
     * @param salt the salt
     * @return the string
     */
    private static String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String saltedPassword = salt + password;
            byte[] hashBytes = md.digest(saltedPassword.getBytes());
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (Exception e) {
            throw new RuntimeException("Hashing error", e);
        }
    }
    
    /**
     * Encrypt all plain passwords.
     */
    public static void encryptAllPlainPasswords() {
        DBConnect db = new DBConnect();
        String selectSQL = "SELECT UserID, Password FROM Users";
        ResultSet rs = db.getResults(selectSQL);

        try {
            while (rs.next()) {
                int userID = rs.getInt("UserID");
                String plainPassword = rs.getString("Password");

                // Skip if already encrypted
                if (PasswordSecurity.isEncrypted(plainPassword)) {
                    continue;
                }

                // Encrypt the password
                String encryptedPassword = PasswordSecurity.encrypt(plainPassword);

                // Update it in the database
                String updateSQL = "UPDATE Users SET Password = '" + encryptedPassword +
                                   "' WHERE UserID = " + userID;
                db.update(updateSQL);
            }

            rs.close();
            System.out.println("All plaintext passwords have been encrypted.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}