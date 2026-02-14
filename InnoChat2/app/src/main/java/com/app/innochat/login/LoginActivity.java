package com.app.innochat.login;




import androidx.appcompat.app.AppCompatActivity;

import com.innochat.R;
import com.innochat.main.MainActivity;
import com.innochat.registration.UserRegistrationActivity;

import java.awt.Button;

import javax.swing.text.View;

public class LoginActivity extends AppCompatActivity {

    private EditText etAccountNumber;
    private EditText etPassword;
    private Button btnLogin;
    private TextView tvRegister;
    private ProgressBar progressBar;
    private LoginPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        presenter = new LoginPresenter(this);
        initViews();
        setupListeners();
        checkExistingLogin();
    }

    private void initViews() {
        etAccountNumber = findViewById(R.id.et_account_number);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        tvRegister = findViewById(R.id.tv_register);
        progressBar = findViewById(R.id.progress_bar);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToRegistration();
            }
        });
    }

    private void login() {
        String accountNumber = etAccountNumber.getText().toString().trim();
        String password = etPassword.getText().toString();

        // Basic validation
        if (accountNumber.isEmpty()) {
            etAccountNumber.setError("Please enter your account number");
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Please enter your password");
            return;
        }

        // Show progress
        showLoading(true);

        // Attempt login
        presenter.loginUser(accountNumber, password);
    }

    private void navigateToRegistration() {
        Intent intent = new Intent(this, UserRegistrationActivity.class);
        startActivity(intent);
    }

    private void checkExistingLogin() {
        // Check if user is already logged in using shared preferences
        SharedPreferences prefs = getSharedPreferences("SocialAppPrefs", MODE_PRIVATE);
        String savedAccountNumber = prefs.getString("account_number", null);

        if (savedAccountNumber != null) {
            // We have saved credentials, go directly to main screen
            navigateToMainActivity();
        }
    }

    // Methods called by presenter
    public void showLoginSuccess() {
        showLoading(false);

        // Save login state
        SharedPreferences prefs = getSharedPreferences("SocialAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("account_number", etAccountNumber.getText().toString().trim());
        editor.apply();

        Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
        navigateToMainActivity();
    }

    public void showLoginError(String errorMessage) {
        showLoading(false);
        Toast.makeText(this, "Login failed: " + errorMessage, Toast.LENGTH_LONG).show();
    }

    private void navigateToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void showLoading(boolean isLoading) {
        progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!isLoading);
        etAccountNumber.setEnabled(!isLoading);
        etPassword.setEnabled(!isLoading);
    }
}

