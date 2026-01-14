package com.example.campus_hall_maintenance_system.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface RequestHistoryDao {
    @Insert
    long insert(RequestHistory history);

    @Query("SELECT * FROM request_history WHERE request_id = :requestId ORDER BY timestamp DESC")
    LiveData<List<RequestHistory>> getForRequestLive(long requestId);
}
