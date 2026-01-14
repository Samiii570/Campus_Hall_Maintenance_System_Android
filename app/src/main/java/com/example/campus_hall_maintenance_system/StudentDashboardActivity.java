package com.example.campus_hall_maintenance_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_hall_maintenance_system.data.MaintenanceRequest;
import com.example.campus_hall_maintenance_system.viewmodel.RequestViewModel;

import java.util.ArrayList;

public class StudentDashboardActivity extends AppCompatActivity {
    private RequestViewModel vm;
    private long userId;
    private RequestAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);
        userId = getIntent().getLongExtra("userId", -1);

        findViewById(R.id.btnSubmitRequest).setOnClickListener(v -> {
            Intent it = new Intent(this, SubmitRequestActivity.class);
            it.putExtra("userId", userId);
            startActivity(it);
        });

        RecyclerView rv = findViewById(R.id.rvRequests);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RequestAdapter(new ArrayList<>(), this::openDetail);
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(RequestViewModel.class);
        vm.getRequestsByRequester(userId).observe(this, requests -> {
            adapter.setItems(requests);
        });
    }

    private void openDetail(MaintenanceRequest r) {
        Intent it = new Intent(this, RequestDetailActivity.class);
        it.putExtra("requestId", r.id);
        it.putExtra("userId", userId);
        it.putExtra("role", "STUDENT");
        startActivity(it);
    }
}
