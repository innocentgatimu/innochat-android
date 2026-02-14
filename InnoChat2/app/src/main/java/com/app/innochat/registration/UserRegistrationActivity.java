package com.app.innochat.registration;


import static androidx.core.content.ContextCompat.startActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.app.innochat.main.MainActivity;
import com.innochat.R;
import com.innochat.model.User;
import com.innochat.utils.ImageUtils;
import com.innochat.utils.ValidationUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class UserRegistrationActivity extends AppCompatActivity {

    private static final String TAG = "UserRegistrationActivity";
    private static final int REQUEST_CAMERA_PERMISSION = 100;
    private static final int REQUEST_ID_FRONT_CAPTURE = 101;
    private static final int REQUEST_ID_BACK_CAPTURE = 102;
    private static final int REQUEST_FACE_CAPTURE = 103;
    private static final int REQUEST_GALLERY_ID_FRONT = 104;
    private static final int REQUEST_GALLERY_ID_BACK = 105;

    private ImageView ivIdFront, ivIdBack, ivFacePhoto;
    private EditText etEmail, etPassword, etConfirmPassword;
    private Button btnCaptureIdFront, btnCaptureIdBack, btnCaptureFace;
    private Button btnUploadIdFront, btnUploadIdBack, btnRegister;

    private String currentPhotoPath;
    private Uri idFrontUri, idBackUri, facePhotoUri;
    private RegistrationPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_registration);

        presenter = new RegistrationPresenter(this);
        initViews();
        setupListeners();
    }

    private void initViews() {
        ivIdFront = findViewById(R.id.iv_id_front);
        ivIdBack = findViewById(R.id.iv_id_back);
        ivFacePhoto = findViewById(R.id.iv_face_photo);

        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);

        btnCaptureIdFront = findViewById(R.id.btn_capture_id_front);
        btnCaptureIdBack = findViewById(R.id.btn_capture_id_back);
        btnCaptureFace = findViewById(R.id.btn_capture_face);

        btnUploadIdFront = findViewById(R.id.btn_upload_id_front);
        btnUploadIdBack = findViewById(R.id.btn_upload_id_back);
        btnRegister = findViewById(R.id.btn_register);
    }

    private void setupListeners() {
        btnCaptureIdFront.setOnClickListener(v -> checkCameraPermissionAndCapture(REQUEST_ID_FRONT_CAPTURE));
        btnCaptureIdBack.setOnClickListener(v -> checkCameraPermissionAndCapture(REQUEST_ID_BACK_CAPTURE));
        btnCaptureFace.setOnClickListener(v -> checkCameraPermissionAndCapture(REQUEST_FACE_CAPTURE));

        btnUploadIdFront.setOnClickListener(v -> openGallery(REQUEST_GALLERY_ID_FRONT));
        btnUploadIdBack.setOnClickListener(v -> openGallery(REQUEST_GALLERY_ID_BACK));

        btnRegister.setOnClickListener(v -> validateAndRegister());
    }

    private void checkCameraPermissionAndCapture(int requestCode) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
        } else {
            dispatchTakePictureIntent(requestCode);
        }
    }

    private void openGallery(int requestCode) {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(galleryIntent, requestCode);
    }

    private void dispatchTakePictureIntent(int requestCode) {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                Log.e(TAG, "Error creating image file", ex);
                Toast.makeText(this, "Error creating image file", Toast.LENGTH_SHORT).show();
            }

            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.yoursocialapp.fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);

                // Store URI based on request type
                switch (requestCode) {
                    case REQUEST_ID_FRONT_CAPTURE:
                        idFrontUri = photoURI;
                        break;
                    case REQUEST_ID_BACK_CAPTURE:
                        idBackUri = photoURI;
                        break;
                    case REQUEST_FACE_CAPTURE:
                        facePhotoUri = photoURI;
                        break;
                }

                startActivityForResult(takePictureIntent, requestCode);
            }
        }
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,
                ".jpg",
                storageDir
        );
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Camera permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            switch (requestCode) {
                case REQUEST_ID_FRONT_CAPTURE:
                    processAndDisplayImage(idFrontUri, ivIdFront);
                    break;
                case REQUEST_ID_BACK_CAPTURE:
                    processAndDisplayImage(idBackUri, ivIdBack);
                    break;
                case REQUEST_FACE_CAPTURE:
                    processAndDisplayImage(facePhotoUri, ivFacePhoto);
                    break;
                case REQUEST_GALLERY_ID_FRONT:
                    if (data != null) {
                        idFrontUri = data.getData();
                        processAndDisplayImage(idFrontUri, ivIdFront);
                    }
                    break;
                case REQUEST_GALLERY_ID_BACK:
                    if (data != null) {
                        idBackUri = data.getData();
                        processAndDisplayImage(idBackUri, ivIdBack);
                    }
                    break;
            }
        }
    }

    private void processAndDisplayImage(Uri imageUri, ImageView imageView) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
            // Optionally resize the bitmap to a manageable size
            Bitmap resizedBitmap = ImageUtils.getResizedBitmap(bitmap, 800);
            imageView.setImageBitmap(resizedBitmap);
            imageView.setVisibility(View.VISIBLE);
        } catch (IOException e) {
            Log.e(TAG, "Error processing image", e);
            Toast.makeText(this, "Error processing image", Toast.LENGTH_SHORT).show();
        }
    }

    private void validateAndRegister() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        // Validate inputs
        if (!ValidationUtils.isValidEmail(email)) {
            etEmail.setError("Please enter a valid email address");
            return;
        }

        if (!ValidationUtils.isValidPassword(password)) {
            etPassword.setError("Password must be at least 8 characters with letters and numbers");
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            return;
        }

        // Check if all required images are captured
        if (idFrontUri == null || idBackUri == null || facePhotoUri == null) {
            Toast.makeText(this, "Please capture all required images", Toast.LENGTH_SHORT).show();
            return;
        }

        // Generate unique account number (10 digits)
        String accountNumber = generateUniqueAccountNumber();

        // Create user object
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(password); // In production, hash this before storing
        newUser.setAccountNumber(accountNumber);
        newUser.setIdFrontUri(idFrontUri.toString());
        newUser.setIdBackUri(idBackUri.toString());
        newUser.setFacePhotoUri(facePhotoUri.toString());

        // Register the user through presenter
        presenter.registerUser(newUser);
    }

    private String generateUniqueAccountNumber() {
        // Generate a random 10-digit number
        Random random = new Random();
        StringBuilder accountNumber = new StringBuilder();

        // First digit should not be 0
        accountNumber.append(1 + random.nextInt(9));

        // Append 9 more random digits
        for (int i = 0; i < 9; i++) {
            accountNumber.append(random.nextInt(10));
        }

        return accountNumber.toString();
    }

    // Methods called by presenter
    public void showRegistrationSuccess(String accountNumber) {
        Toast.makeText(this, "Registration successful! Your account number is: " + accountNumber, Toast.LENGTH_LONG).show();
        // Navigate to login or home screen
        //save registration status
        getSharedPreferences("UserPrefs", MODE_PRIVATE)
                .edit()
                        .putBoolean("isRegistered",true)
                                .apply();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    public void showRegistrationError(String errorMessage) {
        Toast.makeText(this, "Registration failed: " + errorMessage, Toast.LENGTH_LONG).show();
    }
}

