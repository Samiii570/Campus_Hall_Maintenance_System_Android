package com.example.campus_hall_maintenance_system.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo(name = "username")
    public String username;

    @ColumnInfo(name = "password_hash")
    public String passwordHash;

    @ColumnInfo(name = "salt")
    public String salt;

    @ColumnInfo(name = "full_name")
    public String fullName;

    @ColumnInfo(name = "role")
    public String role; // STUDENT/ADMIN/TECH

    @ColumnInfo(name = "created_at")
    public long createdAt;

    public User(String username, String passwordHash, String salt, String fullName, String role, long createdAt) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.salt = salt;
        this.fullName = fullName;
        this.role = role;
        this.createdAt = createdAt;
    }
}
