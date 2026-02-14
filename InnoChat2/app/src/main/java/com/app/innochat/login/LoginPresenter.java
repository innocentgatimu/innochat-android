package com.app.innochat.login;

import android.util.Log;

import com.yoursocialapp.model.User;
import com.yoursocialapp.repository.UserRepository;

public class LoginPresenter {

    private static final String TAG = "LoginPresenter";

    private LoginActivity view;
    private UserRepository userRepository;

    public LoginPresenter(LoginActivity view) {
        this.view = view;
        this.userRepository = new UserRepository();
    }

    public void loginUser(String accountNumber, String password) {
        // Check if the user exists using account number
        userRepository.getUserByAccountNumber(accountNumber, new UserRepository.UserCallback() {
            @Override
            public void onSuccess(User user) {
                // Check if the password matches
                if (user != null && user.getPassword().equals(password)) {
                    // In a real app, you would use password hashing and secure comparison

                    // Save user as current logged in user
                    userRepository.setCurrentUser(user);

                    // Notify view
                    view.showLoginSuccess();

                    Log.d(TAG, "Login successful for user: " + user.getEmail());
                } else {
                    // Password doesn't match or user is null
                    view.showLoginError("Invalid account number or password");
                }
            }

            @Override
            public void onError(String errorMessage) {
                view.showLoginError(errorMessage);
                Log.e(TAG, "Login error: " + errorMessage);
            }
        });
    }
}

