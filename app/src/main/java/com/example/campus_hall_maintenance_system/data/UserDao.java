package com.example.campus_hall_maintenance_system.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    long insert(User user);

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User findByUsername(String username);

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    User findById(long id);

    @Query("SELECT * FROM users WHERE role = 'TECHNICIAN'")
    List<User> getTechnicians();

    @Query("SELECT * FROM users")
    LiveData<List<User>> getAllUsersLive();
}
