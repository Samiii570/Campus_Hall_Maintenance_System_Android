package com.example.campus_hall_maintenance_system.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.campus_hall_maintenance_system.data.AppRepository;
import com.example.campus_hall_maintenance_system.data.MaintenanceRequest;
import com.example.campus_hall_maintenance_system.data.RequestHistory;

import java.util.List;

public class RequestViewModel extends AndroidViewModel {
    private final AppRepository repo;

    public RequestViewModel(@NonNull Application application) {
        super(application);
        repo = new AppRepository(application.getApplicationContext());
    }

    public MaintenanceRequest getRequestById(long id) {
        return repo.getRequestById(id);
    }

    public long createRequest(MaintenanceRequest r) {
        return repo.createRequest(r);
    }

    public void changeRequestStatus(long requestId, long changedByUserId, String newStatus, String comment) {
        new Thread(() -> repo.changeRequestStatus(requestId, changedByUserId, newStatus, comment)).start();
    }

    public void assignTechnician(long requestId, long techId, long userId, String comment) {
         repo.assignTechnician(requestId, techId, userId, comment);
    }

    public List<com.example.campus_hall_maintenance_system.data.User> getTechniciansSync() { return repo.getTechniciansSync(); }

    public LiveData<List<MaintenanceRequest>> getAllRequestsLive() { return repo.getAllRequestsLive(); }
    public LiveData<List<MaintenanceRequest>> getRequestsByRequester(long userId) { return repo.getRequestsByRequester(userId); }
    public LiveData<List<MaintenanceRequest>> getRequestsByTech(long techId) { return repo.getRequestsByTech(techId); }
    public LiveData<List<RequestHistory>> getHistoryForRequest(long requestId) { return repo.getHistoryForRequest(requestId); }
}
