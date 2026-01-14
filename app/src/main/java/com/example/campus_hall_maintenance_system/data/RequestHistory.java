package com.example.campus_hall_maintenance_system.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "request_history")
public class RequestHistory {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo(name = "request_id")
    public long requestId;

    @ColumnInfo(name = "changed_by_user_id")
    public long changedByUserId;

    @ColumnInfo(name = "old_status")
    public String oldStatus;

    @ColumnInfo(name = "new_status")
    public String newStatus;

    @ColumnInfo(name = "comment")
    public String comment;

    @ColumnInfo(name = "timestamp")
    public long timestamp;

    public RequestHistory(long requestId, long changedByUserId, String oldStatus, String newStatus, String comment, long timestamp) {
        this.requestId = requestId;
        this.changedByUserId = changedByUserId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.comment = comment;
        this.timestamp = timestamp;
    }
}
