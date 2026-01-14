package com.example.campus_hall_maintenance_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.campus_hall_maintenance_system.data.User;
import com.example.campus_hall_maintenance_system.viewmodel.LoginViewModel;

public class LoginActivity extends AppCompatActivity {
    private LoginViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUser = findViewById(R.id.etUsername);
        EditText etPass = findViewById(R.id.etPassword);
        Button btn = findViewById(R.id.btnLogin);
        TextView tvError = findViewById(R.id.tvError);

        TextView tvRegister = findViewById(R.id.tvRegisterLink);
        
        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        vm = new ViewModelProvider(this).get(LoginViewModel.class);
        vm.getCurrentUser().observe(this, user -> {
            if (user != null) navigateToRole(user);
        });
        vm.getError().observe(this, err -> {
            if (err != null) {
                tvError.setText(err);
                tvError.setVisibility(View.VISIBLE);
            }
        });

        btn.setOnClickListener(v -> {
            tvError.setVisibility(View.GONE);
            String u = etUser.getText().toString().trim();
            String p = etPass.getText().toString();
            if (u.isEmpty() || p.isEmpty()) {
                tvError.setText("Enter username and password");
                tvError.setVisibility(View.VISIBLE);
                return;
            }
            vm.login(u, p);
        });
    }

    private void navigateToRole(User u) {
        Intent it;
        switch (u.role) {
            case "ADMIN":
                it = new Intent(this, AdminDashboardActivity.class);
                break;
            case "TECHNICIAN":
                it = new Intent(this, TechnicianDashboardActivity.class);
                break;
            default:
                it = new Intent(this, StudentDashboardActivity.class);
                break;
        }
        it.putExtra("userId", u.id);
        startActivity(it);
        finish();
    }
}
