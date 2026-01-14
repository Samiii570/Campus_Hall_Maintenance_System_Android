package com.example.campus_hall_maintenance_system.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "requests")
public class MaintenanceRequest {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo(name = "requester_user_id")
    public long requesterUserId;

    @ColumnInfo(name = "hall_name")
    public String hallName;

    @ColumnInfo(name = "room_number")
    public String roomNumber;

    @ColumnInfo(name = "issue_type")
    public String issueType;

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "priority")
    public String priority; // LOW/MED/HIGH

    @ColumnInfo(name = "status")
    public String status; // PENDING/ASSIGNED/IN_PROGRESS/COMPLETED/REJECTED

    @ColumnInfo(name = "assigned_tech_id")
    public Long assignedTechId; // nullable

    @ColumnInfo(name = "created_at")
    public long createdAt;

    @ColumnInfo(name = "updated_at")
    public long updatedAt;

    public MaintenanceRequest(long requesterUserId, String hallName, String roomNumber, String issueType, String description, String priority, String status, Long assignedTechId, long createdAt, long updatedAt) {
        this.requesterUserId = requesterUserId;
        this.hallName = hallName;
        this.roomNumber = roomNumber;
        this.issueType = issueType;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignedTechId = assignedTechId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
