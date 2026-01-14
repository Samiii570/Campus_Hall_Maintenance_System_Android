package com.example.campus_hall_maintenance_system;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_hall_maintenance_system.viewmodel.RequestViewModel;

import java.util.ArrayList;

public class TechnicianDashboardActivity extends AppCompatActivity {
    private RequestViewModel vm;
    private long userId;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technician_dashboard);
        userId = getIntent().getLongExtra("userId", -1);

        RecyclerView rv = findViewById(R.id.rvTechRequests);
        rv.setLayoutManager(new LinearLayoutManager(this));
        RequestAdapter adapter = new RequestAdapter(new ArrayList<>(), r -> {
            android.content.Intent intent = new android.content.Intent(this, RequestDetailActivity.class);
            intent.putExtra("requestId", r.id);
            intent.putExtra("userId", userId);
            intent.putExtra("role", "TECHNICIAN");
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(RequestViewModel.class);
        vm.getRequestsByTech(userId).observe(this, requests -> adapter.setItems(requests));
    }
}
