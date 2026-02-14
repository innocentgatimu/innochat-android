package com.app.innochat.repository;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.innochat.model.User;
import com.innochat.registration.RegistrationPresenter;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * Repository class for handling user data operations
 * In a real application, this would interact with a backend API or local database
 */
public class UserRepository {
    private static final String TAG = "UserRepository";

    // In-memory storage for demo purposes (replace with actual database/API calls)
    private static final Map<String, User> usersByEmail = new HashMap<>();
    private static final Map<String, User> usersByAccountNumber = new HashMap<>();

    private static User currentUser;

    // User data persistence would be handled by a real DB in production
    // This is just to simulate persistence across app restarts and reinstalls
    static {
        // Simulate some pre-existing users for testing
        User testUser = new User("test@example.com", "Password123", "1234567890");
        testUser.setIdFrontUri("content://com.yoursocialapp.fileprovider/my_images/id_front.jpg");
        testUser.setIdBackUri("content://com.yoursocialapp.fileprovider/my_images/id_back.jpg");
        testUser.setFacePhotoUri("content://com.yoursocialapp.fileprovider/my_images/face.jpg");

        usersByEmail.put(testUser.getEmail(), testUser);
        usersByAccountNumber.put(testUser.getAccountNumber(), testUser);
    }

    public void registerUser(User user, RegistrationPresenter.RegistrationCallback callback) {
        // Simulate network delay
        new Thread(() -> {
            try {
                // Wait for 1 second to simulate network delay
                Thread.sleep(1000);

                // Check if user already exists
                if (usersByEmail.containsKey(user.getEmail())) {
                    // Notify on main thread
                    android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                    mainHandler.post(() -> callback.onError("User with this email already exists"));
                    return;
                }

                // Store user in our repository
                usersByEmail.put(user.getEmail(), user);
                usersByAccountNumber.put(user.getAccountNumber(), user);

                // Log success
                Log.d(TAG, "User registered successfully: " + user.getEmail() + " with account number: " + user.getAccountNumber());

                // Notify success on main thread
                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(() -> callback.onSuccess(user.getAccountNumber()));

            } catch (Exception e) {
                Log.e(TAG, "Error registering user", e);
                // Notify error on main thread
                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(() -> callback.onError("Registration failed: " + e.getMessage()));
            }
        }).start();
    }

    public void uploadImage(File imageFile, String fileName, RegistrationPresenter.UploadCallback callback) {
        // Simulate network delay for upload
        new Thread(() -> {
            try {
                // Wait for 1 second to simulate network delay
                Thread.sleep(1000);

                // In a real app, you would upload the file to a server here
                Log.d(TAG, "Image uploaded: " + fileName + " Size: " + imageFile.length() + " bytes");

                // Notify success on main thread
                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(callback::onSuccess);

            } catch (Exception e) {
                Log.e(TAG, "Error uploading image", e);
                // Notify error on main thread
                android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                mainHandler.post(() -> callback.onError("Upload failed: " + e.getMessage()));
            }
        }).start();
    }

    public User getUserByAccountNumber(String accountNumber, usercallback callback) {

        new Thread(() -> {
            try {
                // Wait for 1 second to simulate network delay
                Thread.sleep(1000);

                User user = usersByAccountNumber.get(accountNumber);

                // Notify on main thread
                Handler mainHandler = new Handler(Looper.getMainLooper());
                if (user != null) {
                    mainHandler.post(() -> callback.onSuccess(user));
                } else {
                    mainHandler.post(() -> callback.onError("User not found with this account number"));
                }

            } catch (Exception e) {
                Log.e(TAG, "Error getting user", e);
                // Notify error on main thread
                Handler mainHandler = new Handler(Looper.getMainLooper());
                mainHandler.post(() -> callback.onError("Error: " + e.getMessage()));
            }
        }).start();



    public User getUserByEmail(String email) {
        return usersByEmail.get(email);
    }
    public void setCurrentUser(User user) {
        currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    // Interface for async user retrieval
    public interface UserCallback {
        void onSuccess(User user);
        void onError(String errorMessage);
    }
}


