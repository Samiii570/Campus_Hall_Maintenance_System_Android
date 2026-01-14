package com.example.campus_hall_maintenance_system.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface RequestDao {
    @Insert
    long insert(MaintenanceRequest request);

    @Update
    void update(MaintenanceRequest request);

    @Delete
    void delete(MaintenanceRequest request);

    @Query("SELECT * FROM requests ORDER BY updated_at DESC")
    LiveData<List<MaintenanceRequest>> getAllLive();

    @Query("SELECT * FROM requests WHERE requester_user_id = :userId ORDER BY updated_at DESC")
    LiveData<List<MaintenanceRequest>> getByRequesterLive(long userId);

    @Query("SELECT * FROM requests WHERE assigned_tech_id = :techId ORDER BY updated_at DESC")
    LiveData<List<MaintenanceRequest>> getByAssignedTechLive(long techId);

    @Query("SELECT * FROM requests WHERE id = :id LIMIT 1")
    MaintenanceRequest findById(long id);
}
