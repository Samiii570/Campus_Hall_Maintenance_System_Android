package com.example.campus_hall_maintenance_system;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_hall_maintenance_system.data.MaintenanceRequest;
import com.example.campus_hall_maintenance_system.data.RequestHistory;
import com.example.campus_hall_maintenance_system.data.User;
import com.example.campus_hall_maintenance_system.viewmodel.RequestViewModel;

import java.util.ArrayList;
import java.util.List;

public class RequestDetailActivity extends AppCompatActivity {
    private long requestId;
    private long currentUserId;
    private String userRole;
    private RequestViewModel vm;
    private MaintenanceRequest currentRequest;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_detail);
        requestId = getIntent().getLongExtra("requestId", -1);
        currentUserId = getIntent().getLongExtra("userId", -1);
        userRole = getIntent().getStringExtra("role");

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);
        LinearLayout actionLayout = findViewById(R.id.layoutActions);
        Button btnAssign = findViewById(R.id.btnAssign);
        Button btnComplete = findViewById(R.id.btnComplete);
        RecyclerView rv = findViewById(R.id.rvHistory);

        rv.setLayoutManager(new LinearLayoutManager(this));
        HistoryAdapter adapter = new HistoryAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(RequestViewModel.class);

        // Fetch Data
        vm.getHistoryForRequest(requestId).observe(this, adapter::setItems);

        loadRequest(tvTitle, tvDesc, actionLayout, btnAssign, btnComplete);

        btnAssign.setOnClickListener(v -> showAssignDialog());
        btnComplete.setOnClickListener(v -> updateStatus("COMPLETED", "Work updated by technician"));
    }

    private void loadRequest(TextView tvTitle, TextView tvDesc, LinearLayout actionLayout, Button btnAssign, Button btnComplete) {
        new Thread(() -> {
            currentRequest = vm.getRequestById(requestId);
            runOnUiThread(() -> {
                if (currentRequest != null) {
                    tvTitle.setText(currentRequest.issueType + " — " + currentRequest.hallName);
                    String status = currentRequest.status != null ? currentRequest.status : "UNKNOWN";
                    
                    StringBuilder sb = new StringBuilder();
                    sb.append("Room: ").append(currentRequest.roomNumber).append("\n");
                    sb.append("Priority: ").append(currentRequest.priority).append("\n");
                    sb.append("Status: ").append(status).append("\n\n");
                    sb.append("Description:\n").append(currentRequest.description);
                    
                    tvDesc.setText(sb.toString());

                    // UI Logic for Actions
                    actionLayout.setVisibility(View.GONE);
                    btnAssign.setVisibility(View.GONE);
                    btnComplete.setVisibility(View.GONE);

                    if ("ADMIN".equals(userRole)) {
                        if ("PENDING".equals(status)) {
                            actionLayout.setVisibility(View.VISIBLE);
                            btnAssign.setVisibility(View.VISIBLE);
                            btnAssign.setText("Unassigned — Assign Technician");
                        } else if ("ASSIGNED".equals(status)) {
                            actionLayout.setVisibility(View.VISIBLE);
                            btnAssign.setVisibility(View.VISIBLE);
                            btnAssign.setText("Re-assign Technician");
                        }
                    } else if ("TECHNICIAN".equals(userRole)) {
                         // Only if assigned to this tech
                         if (currentRequest.assignedTechId != null && currentRequest.assignedTechId == currentUserId && ("ASSIGNED".equals(status) || "IN_PROGRESS".equals(status))) {
                             actionLayout.setVisibility(View.VISIBLE);
                             btnComplete.setVisibility(View.VISIBLE);
                             if ("ASSIGNED".equals(status)) {
                                 btnComplete.setText("Start Work");
                                 btnComplete.setOnClickListener(v -> updateStatus("IN_PROGRESS", "Technician started work"));
                             } else {
                                 btnComplete.setText("Mark Completed");
                                 btnComplete.setOnClickListener(v -> updateStatus("COMPLETED", "Technician finished work"));
                             }
                         }
                    }
                }
            });
        }).start();
    }

    private void showAssignDialog() {
        // Fetch technicians
        new Thread(() -> {
            List<User> techs = vm.getTechniciansSync();
            runOnUiThread(() -> {
                if (techs.isEmpty()) {
                    Toast.makeText(this, "No technicians available to assign.", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                String[] names = new String[techs.size()];
                for(int i=0; i<techs.size(); i++) names[i] = techs.get(i).username;

                new AlertDialog.Builder(this)
                    .setTitle("Assign Technician")
                    .setItems(names, (dialog, which) -> {
                        User selected = techs.get(which);
                        assignTech(selected);
                    })
                    .show();
            });
        }).start();
    }
    
    private void assignTech(User tech) {
        new Thread(() -> {
            vm.changeRequestStatus(requestId, currentUserId, "ASSIGNED", "Assigned to " + tech.username);
            // Updating assignedTechId specifically needs repository support or DAO update.
            // AppRepository.changeRequestStatus only toggles status/history but doesn't set assignedTechId.
            // I need to update AppRepository to handle tech assignment.
            
            // Assuming I'll fix AppRepository in a moment (crucial step). 
            // For now, let's call a method I will create in ViewModel.
            vm.assignTechnician(requestId, tech.id, currentUserId, "Assigned to " + tech.username);
            
            runOnUiThread(() -> {
                Toast.makeText(this, "Assigned to " + tech.username, Toast.LENGTH_SHORT).show();
                recreate(); // Reload UI
            });
        }).start();
    }

    private void updateStatus(String newStatus, String comment) {
        new Thread(() -> {
            vm.changeRequestStatus(requestId, currentUserId, newStatus, comment);
            runOnUiThread(() -> {
                Toast.makeText(this, "Status updated to " + newStatus, Toast.LENGTH_SHORT).show();
                recreate();
            });
        }).start();
    }

    static class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HVH> {
        private List<RequestHistory> items;
        HistoryAdapter(List<RequestHistory> items) { this.items = items; }
        @Override public HVH onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            TextView v = new TextView(parent.getContext());
            v.setPadding(16, 16, 16, 16);
            v.setTextSize(14);
            return new HVH(v);
        }
        @Override public void onBindViewHolder(HVH holder, int position) {
            RequestHistory h = items.get(position);
            String time = android.text.format.DateFormat.format("MM/dd HH:mm", h.timestamp).toString();
            ((TextView)holder.itemView).setText(time + " - " + h.newStatus + ": " + h.comment);
        }
        @Override public int getItemCount() { return items.size(); }
        void setItems(List<RequestHistory> items) { this.items = items; notifyDataSetChanged(); }
        static class HVH extends RecyclerView.ViewHolder { HVH(View v){ super(v); } }
    }
}
