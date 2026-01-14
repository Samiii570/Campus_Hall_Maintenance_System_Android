package com.example.campus_hall_maintenance_system;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_hall_maintenance_system.viewmodel.RequestViewModel;

import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {
    private RequestViewModel vm;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        long uId = getIntent().getLongExtra("userId", -1);

        RecyclerView rv = findViewById(R.id.rvAllRequests);
        rv.setLayoutManager(new LinearLayoutManager(this));
        RequestAdapter adapter = new RequestAdapter(new ArrayList<>(), r -> {
            Intent intent = new Intent(this, RequestDetailActivity.class);
            intent.putExtra("requestId", r.id);
            intent.putExtra("userId", uId);
            intent.putExtra("role", "ADMIN");
            startActivity(intent);
        });
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(RequestViewModel.class);
        vm.getAllRequestsLive().observe(this, requests -> adapter.setItems(requests));
    }
}
