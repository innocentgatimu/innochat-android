package com.app.innochat.registration;

import android.net.Uri;
import android.util.Log;

import com.innochat.model.User;
import com.innochat.repository.UserRepository;

import java.io.File;

public class RegistrationPresenter {
    private static final String TAG = "RegistrationPresenter";

    private UserRegistrationActivity view;
    private UserRepository userRepository;

    public RegistrationPresenter(UserRegistrationActivity view) {
        this.view = view;
        this.userRepository = new UserRepository();
    }

    public void registerUser(User user) {
        // First upload the images to server or local storage
        uploadImages(user, new UploadCallback() {
            @Override
            public void onSuccess() {
                // After images are uploaded, register the user
                userRepository.registerUser(user, new RegistrationCallback() {
                    @Override
                    public void onSuccess(String accountNumber) {
                        view.showRegistrationSuccess(accountNumber);
                    }

                    @Override
                    public void onError(String errorMessage) {
                        view.showRegistrationError(errorMessage);
                    }
                });
            }

            @Override
            public void onError(String errorMessage) {
                view.showRegistrationError("Failed to upload images: " + errorMessage);
            }
        });
    }

    private void uploadImages(User user, UploadCallback callback) {
        // Here you would typically upload images to a server
        // For demonstration, we'll simulate the upload

        try {
            // Get files from URIs
            File idFrontFile = new File(Uri.parse(user.getIdFrontUri()).getPath());
            File idBackFile = new File(Uri.parse(user.getIdBackUri()).getPath());
            File facePhotoFile = new File(Uri.parse(user.getFacePhotoUri()).getPath());

            // Check if files exist
            if (!idFrontFile.exists() || !idBackFile.exists() || !facePhotoFile.exists()) {
                callback.onError("One or more image files not found");
                return;
            }

            // In a real app, you would use a service like Retrofit to upload these files
            // For now, simulate a successful upload
            userRepository.uploadImage(idFrontFile, "id_front_" + user.getAccountNumber(), new UploadCallback() {
                @Override
                public void onSuccess() {
                    userRepository.uploadImage(idBackFile, "id_back_" + user.getAccountNumber(), new UploadCallback() {
                        @Override
                        public void onSuccess() {
                            userRepository.uploadImage(facePhotoFile, "face_" + user.getAccountNumber(), callback);
                        }

                        @Override
                        public void onError(String errorMessage) {
                            callback.onError(errorMessage);
                        }
                    });
                }

                @Override
                public void onError(String errorMessage) {
                    callback.onError(errorMessage);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Error uploading images", e);
            callback.onError("Error processing images: " + e.getMessage());
        }
    }

    // Callback interfaces
    public interface RegistrationCallback {
        void onSuccess(String accountNumber);
        void onError(String errorMessage);
    }

    public interface UploadCallback {
        void onSuccess();
        void onError(String errorMessage);
    }
}

