package com.example.campus_hall_maintenance_system;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.campus_hall_maintenance_system.viewmodel.RegisterViewModel;

public class RegisterActivity extends AppCompatActivity {
    private RegisterViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        vm = new ViewModelProvider(this).get(RegisterViewModel.class);

        EditText etName = findViewById(R.id.etFullName);
        EditText etUser = findViewById(R.id.etRegUsername);
        EditText etPass = findViewById(R.id.etRegPassword);
        EditText etConfirm = findViewById(R.id.etRegConfirmPassword);
        Spinner spRole = findViewById(R.id.spRole);
        Button btnReg = findViewById(R.id.btnRegister);
        TextView tvLogin = findViewById(R.id.tvLoginLink);
        TextView tvError = findViewById(R.id.tvRegError);

        // Setup Spinner
        String[] roles = {"STUDENT", "TECHNICIAN"}; // Admin usually pre-created
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roles);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRole.setAdapter(adapter);

        vm.getRegistrationSuccess().observe(this, success -> {
            if (success) {
                Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();
                finish(); // Go back to login
            }
        });

        vm.getError().observe(this, err -> {
            if (err != null) {
                tvError.setText(err);
                tvError.setVisibility(View.VISIBLE);
            }
        });

        btnReg.setOnClickListener(v -> {
            tvError.setVisibility(View.GONE);
            String name = etName.getText().toString().trim();
            String u = etUser.getText().toString().trim();
            String p = etPass.getText().toString();
            String c = etConfirm.getText().toString();
            String role = spRole.getSelectedItem().toString();

            if (name.isEmpty() || u.isEmpty() || p.isEmpty()) {
                tvError.setText("Please fill all fields");
                tvError.setVisibility(View.VISIBLE);
                return;
            }

            if (!p.equals(c)) {
                tvError.setText("Passwords do not match");
                tvError.setVisibility(View.VISIBLE);
                return;
            }

            vm.register(name, u, p, role);
        });

        tvLogin.setOnClickListener(v -> finish());
    }
}
