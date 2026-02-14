package com.app.innochat.main;

import static androidx.core.content.ContextCompat.startActivity;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.app.innochat.R;
import com.app.innochat.fragments.ChatsFragment;
import com.app.innochat.fragments.DailyDropFragment;
import com.app.innochat.fragments.GroupsFragment;
import com.app.innochat.fragments.ProfileFragment;
import com.app.innochat.fragments.SettingsFragment;
import com.app.innochat.fragments.SocietiesFragment;
import com.innochat.login.LoginActivity;
import com.innochat.model.User;
import com.innochat.repository.UserRepository;

import androidx.fragment.app.Fragment;
import com.app.innochat.fragments.Chats;
import com.app.innochat.fragments.DailyDrop;
import com.app.innochat.fragments.Groups;
import com.app.innochat.fragments.Profile;
import com.app.inochat.fragments.Settings;
import com.app.innochat.fragments.Societies;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.navigation.NavigationView;


import java.awt.Menu;
import java.awt.MenuItem;

import javax.swing.text.View;


public class MainActivity extends AppCompatActivity {
    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_REGISTERED= "isRegistered";
    private TextView tvWelcome;
    private TextView tvAccountNumber;
    private UserRepository userRepository;
    private BottomNavigationView bottomNavigationView;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private BottomNavigationView bottomNavigationView;
    private NavController navController;
    private AppBarConfiguration appBarConfiguration;
    private UserRepository userRepository;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Initialize nav controller with the nav host fragment
        navController = Navigation.findNavController(this, R.id.nav_host_fragment);

        // Configure app bar
        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.chatFragment, R.id.groupFragment, R.id.dailyDropFragment,
                R.id.societiesFragment, R.id.profileFragment)
                .setOpenableLayout(drawerLayout)
                .build();

        // Setup navigation with toolbar, drawer, and bottom nav
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
        NavigationUI.setupWithNavController(bottomNavigationView, navController);

        // Set navigation item selected listener for custom handling if needed
        navigationView.setNavigationItemSelectedListener(this);

        // Setup drawer toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Initialize user repository
        userRepository = new UserRepository();

        // Load and display user info in nav header
        loadUserInfoToNavHeader();
    }

    private void loadUserInfoToNavHeader() {
        // Get current user from repository
        User currentUser = userRepository.getCurrentUser();
        if (currentUser != null) {
            // Find header view and update user info
            View headerView = navigationView.getHeaderView(0);
            TextView usernameTextView = headerView.findViewById(R.id.textViewUsername);
            TextView emailTextView = headerView.findViewById(R.id.textViewEmail);

            // Set user data
            usernameTextView.setText(currentUser.getUsername());
            emailTextView.setText(currentUser.getEmail());
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration) || super.onSupportNavigateUp();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        // Handle navigation item clicks
        int itemId = item.getItemId();

        // Navigate using Navigation component
        boolean handled = NavigationUI.onNavDestinationSelected(item, navController);

        // Close drawer after selection
        drawerLayout.closeDrawer(GravityCompat.START);
        return handled;
    }

    @Override
    public void onBackPressed() {
        // Close drawer on back press if open
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}



    @Override
    protected void onCreate(Bundle savedInstancesState ){
        super .onCreate(savedInstanceState);
        SharedPreferences prefs=
                getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE);
        boolean isRegistered =prefs.getBoolean(MainActivity.KEY_REGISTERED,false);
        if(!isRegistered){
            startActivity(new Intent(this,
                    com.innochat.regestration.UserRegistrationActivity.class));
            finish();
        }
        else{
            //load main content
            setContentView(R.Layout.activity_main);
        }

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        tvWelcome = findViewById(R.id.tv_welcome);
        tvAccountNumber = findViewById(R.id.tv_account_number);

        // Get user repository
        userRepository = new UserRepository();

        // Display user info
        displayUserInfo();
    }

    private void displayUserInfo() {
        // Get current user
        User currentUser = userRepository.getCurrentUser();

        // If no user in memory, try to get from shared prefs
        if (currentUser == null) {
            SharedPreferences prefs = getSharedPreferences("SocialAppPrefs", MODE_PRIVATE);
            String accountNumber = prefs.getString("account_number", null);

            if (accountNumber != null) {
                // Try to get user from repository
                userRepository.getUserByAccountNumber(accountNumber, new UserRepository.UserCallback() {
                    @Override
                    public void onSuccess(User user) {
                        // Display user info
                        updateUI(user);
                    }
                    @Override
                    public void onError(String errorMessage) {
                        // If error, logout and go to login page
                        logout();
                    }
                });
            } else {
                // No saved account, go to login
                logout();
            }
        } else {
            // User is in memory, display info
            updateUI(currentUser);
        }
    }

    private void updateUI(User user) {
        // Set welcome message
        tvWelcome.setText("Welcome, " + user.getEmail());

        // Set account number
        tvAccountNumber.setText("Account Number: " + user.getAccountNumber());
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        // Clear user data
        userRepository.logout();

        // Clear shared preferences
        SharedPreferences prefs = getSharedPreferences("SocialAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.apply();

        // Navigate to login
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

                    @Override
                    protected void onCreate(Bundle savedInstanceState) {
                        super.onCreate(savedInstanceState);
                        EdgeToEdge.enable(this);
                        setContentView(R.layout.activity_main);
                        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                            return insets;
                        });
                        @Override
                        protected void onCreate(Bundle savedInstanceState) {
                            super.onCreate(savedInstanceState);
                            setContentView(R.layout.activity_main);

                            bottomNavigationView = findViewById(R.id.bottom_navigation);
                            bottomNavigationView.setOnNavigationItemSelectedListener(navListener);

                            // Set default fragment
                            getSupportFragmentManager().beginTransaction()
                                    .replace(R.id.fragment_container, new ChatsFragment())
                                    .commit();
                        }

                        private BottomNavigationView.OnNavigationItemSelectedListener navListener =
                                new BottomNavigationView.OnNavigationItemSelectedListener() {
                                    @Override
                                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                                        Fragment selectedFragment = null;

                                        switch (item.getItemId()) {
                                            case R.id.nav_chats:
                                                selectedFragment = new ChatsFragment();
                                                break;
                                            case R.id.nav_groups:
                                                selectedFragment = new GroupsFragment();
                                                break;
                                            case R.id.nav_societies:
                                                selectedFragment = new SocietiesFragment();
                                                break;
                                            case R.id.nav_daily_drop:
                                                selectedFragment = new DailyDropFragment();
                                                break;
                                            case R.id.nav_profile:
                                                selectedFragment = new ProfileFragment();
                                                break;
                                            case R.id.nav_settings:
                                                selectedFragment = new SettingsFragment();
                                                break;
                                        }

                                        if (selectedFragment != null) {
                                            getSupportFragmentManager().beginTransaction()
                                                    .replace(R.id.fragment_container, selectedFragment)
                                                    .commit();
                                        }

                                        return true;
                                    }
                                };
                    }
