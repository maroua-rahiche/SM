
package com.example.SM_Network;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Base64;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "Suna.db";
    public static final String TABLE_NAME = "users";

    private static final String PREFIX = "PBKDF2$";
    private static final int KEY_LENGTH = 256;

    private static final int SHA256_ITERATIONS = 600000;
    private static final int SHA1_ITERATIONS = 1400000;

    private static final SecureRandom RANDOM = new SecureRandom();

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "username TEXT," +
                        "email TEXT," +
                        "password TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {
        // Keep existing users and their data.
        // Do not drop the users table.
    }

    // Select a supported PBKDF2 algorithm
    private static String getAlgorithm() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return "PBKDF2WithHmacSHA256";
        }
        return "PBKDF2WithHmacSHA1";
    }

    private static int getIterations() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return SHA256_ITERATIONS;
        }
        return SHA1_ITERATIONS;
    }

    // Generate password hash using a random salt
    private static String hashPassword(String password)
            throws GeneralSecurityException {

        String algorithm = getAlgorithm();
        int iterations = getIterations();

        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);

        byte[] hash = deriveKey(
                password, salt, iterations, algorithm
        );

        return PREFIX +
                algorithm + "$" +
                iterations + "$" +
                Base64.encodeToString(salt, Base64.NO_WRAP) + "$" +
                Base64.encodeToString(hash, Base64.NO_WRAP);
    }

    // Derive a key from password and salt
    private static byte[] deriveKey(
            String password,
            byte[] salt,
            int iterations,
            String algorithm
    ) throws GeneralSecurityException {

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                iterations,
                KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(algorithm);

            return factory.generateSecret(spec).getEncoded();

        } finally {
            spec.clearPassword();
        }
    }

    // Verify a previously stored password hash
    private static boolean verifyPassword(
            String password,
            String stored
    ) throws GeneralSecurityException {

        String[] parts = stored.split("\\$");

        if (parts.length != 5 || !parts[0].equals("PBKDF2")) {
            return false;
        }

        String algorithm = parts[1];

        if (!algorithm.equals("PBKDF2WithHmacSHA256") &&
                !algorithm.equals("PBKDF2WithHmacSHA1")) {
            return false;
        }

        int iterations = Integer.parseInt(parts[2]);

        if (iterations < 100000 || iterations > 1500000) {
            return false;
        }

        byte[] salt = Base64.decode(parts[3], Base64.NO_WRAP);
        byte[] expected = Base64.decode(parts[4], Base64.NO_WRAP);

        byte[] actual = deriveKey(
                password, salt, iterations, algorithm
        );

        return MessageDigest.isEqual(expected, actual);
    }

    // Register a new user
    public boolean insertUser(
            String username,
            String email,
            String password
    ) {

        if (password == null || password.isEmpty()) {
            return false;
        }

        try {
            String securedPassword = hashPassword(password);

            SQLiteDatabase db = this.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("username", username);
            values.put("email", email);
            values.put("password", securedPassword);

            long result = db.insert(TABLE_NAME, null, values);

            return result != -1;

        } catch (GeneralSecurityException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login and automatically upgrade old plain-text passwords
    public boolean checkUser(String email, String password) {

        if (email == null || password == null) {
            return false;
        }

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_NAME,
                new String[]{"id", "password"},
                "email=?",
                new String[]{email},
                null,
                null,
                null,
                "1"
        );

        if (!cursor.moveToFirst()) {
            cursor.close();
            return false;
        }

        int userId = cursor.getInt(0);
        String storedPassword = cursor.getString(1);

        cursor.close();

        try {

            // New accounts: verify the PBKDF2 hash
            if (storedPassword != null &&
                    storedPassword.startsWith(PREFIX)) {

                return verifyPassword(password, storedPassword);
            }

            // Old accounts: verify their original plain-text password
            if (storedPassword == null ||
                    !MessageDigest.isEqual(
                            storedPassword.getBytes(StandardCharsets.UTF_8),
                            password.getBytes(StandardCharsets.UTF_8)
                    )) {

                return false;
            }

            // Upgrade the old password to a secure hash
            String newHash = hashPassword(password);

            ContentValues values = new ContentValues();
            values.put("password", newHash);

            db.update(
                    TABLE_NAME,
                    values,
                    "id=?",
                    new String[]{String.valueOf(userId)}
            );

            return true;

        } catch (GeneralSecurityException |
                 IllegalArgumentException e) {

            e.printStackTrace();
            return false;
        }
    }
}
