package com.example.campus_hall_maintenance_system;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.campus_hall_maintenance_system.data.MaintenanceRequest;
import com.example.campus_hall_maintenance_system.viewmodel.RequestViewModel;

public class SubmitRequestActivity extends AppCompatActivity {
    private long userId;
    private RequestViewModel vm;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_request);
        userId = getIntent().getLongExtra("userId", -1);

        EditText etHall = findViewById(R.id.etHall);
        EditText etRoom = findViewById(R.id.etRoom);
        EditText etIssue = findViewById(R.id.etIssueType);
        EditText etDesc = findViewById(R.id.etDescription);
        Spinner spPriority = findViewById(R.id.spPriority);

        spPriority.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new String[]{"LOW","MED","HIGH"}));

        Button btn = findViewById(R.id.btnSubmit);
        vm = new ViewModelProvider(this).get(RequestViewModel.class);

        btn.setOnClickListener(v -> {
            String hall = etHall.getText().toString().trim();
            String room = etRoom.getText().toString().trim();
            String issue = etIssue.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String priority = spPriority.getSelectedItem().toString();

            if (hall.isEmpty() || room.isEmpty() || issue.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }
            MaintenanceRequest r = new MaintenanceRequest(userId, hall, room, issue, desc, priority, "PENDING", null, System.currentTimeMillis(), System.currentTimeMillis());
            new Thread(() -> {
                long id = vm.createRequest(r);
                runOnUiThread(() -> {
                    if (id > 0) {
                        Toast.makeText(this, "Request submitted", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Error submitting request", Toast.LENGTH_SHORT).show();
                    }
                });
            }).start();
        });
    }
}
