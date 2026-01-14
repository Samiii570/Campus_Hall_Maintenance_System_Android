package com.example.campus_hall_maintenance_system;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.campus_hall_maintenance_system.data.MaintenanceRequest;

import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.VH> {
    public interface OnClick { void onClick(MaintenanceRequest r); }
    private List<MaintenanceRequest> items;
    private final OnClick onClick;
    private final Context ctx;

    public RequestAdapter(List<MaintenanceRequest> items, OnClick onClick) {
        this.items = items;
        this.onClick = onClick;
        this.ctx = null;
    }

    public RequestAdapter(List<MaintenanceRequest> items, Context ctx, OnClick onClick) {
        this.items = items;
        this.onClick = onClick;
        this.ctx = ctx;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_request, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        MaintenanceRequest r = items.get(position);
        holder.tvTitle.setText(r.issueType);
        holder.tvSubtitle.setText(r.hallName + " - Room " + r.roomNumber);
        holder.tvDescription.setText(r.description);
        holder.tvPriority.setText(r.priority);
        holder.tvStatus.setText(r.status);
        holder.tvDate.setText(android.text.format.DateFormat.format("MMM dd", r.createdAt));

        // Color coding for Status
        int statusColor = Color.DKGRAY;
        switch (r.status) {
            case "PENDING": statusColor = Color.parseColor("#FFA000"); break; // Orange
            case "ASSIGNED": statusColor = Color.parseColor("#1976D2"); break; // Blue
            case "IN_PROGRESS": statusColor = Color.parseColor("#0288D1"); break; // Light Blue
            case "COMPLETED": statusColor = Color.parseColor("#388E3C"); break; // Green
            case "REJECTED": statusColor = Color.parseColor("#D32F2F"); break; // Red
        }
        holder.tvStatus.setTextColor(statusColor);

        // Color coding for Priority label background
        int priorityColor = Color.GRAY;
        if ("HIGH".equals(r.priority)) priorityColor = Color.parseColor("#D32F2F");
        else if ("MED".equals(r.priority)) priorityColor = Color.parseColor("#FBC02D");
        else priorityColor = Color.parseColor("#388E3C"); // LOW
        
        holder.tvPriority.setBackgroundTintList(android.content.res.ColorStateList.valueOf(priorityColor));

        holder.itemView.setOnClickListener(v -> onClick.onClick(r));
    }

    @Override
    public int getItemCount() { return items.size(); }

    public void setItems(List<MaintenanceRequest> items) { this.items = items; notifyDataSetChanged(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvDescription, tvStatus, tvPriority, tvDate;
        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvSubtitle = itemView.findViewById(R.id.tvSubtitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
