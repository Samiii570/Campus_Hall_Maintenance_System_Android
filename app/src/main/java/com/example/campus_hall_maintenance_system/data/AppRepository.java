package com.example.campus_hall_maintenance_system.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;

public class AppRepository {
    private final AppDatabase db;
    private final UserDao userDao;
    private final RequestDao requestDao;
    private final RequestHistoryDao historyDao;

    public AppRepository(Context context) {
        db = AppDatabase.getInstance(context);
        userDao = db.userDao();
        requestDao = db.requestDao();
        historyDao = db.requestHistoryDao();
    }

    public User authenticate(String username, String password) {
        User u = userDao.findByUsername(username);
        if (u == null) return null;
        String hash = SecurityUtils.hashPasswordHex(password, u.salt);
        if (hash.equals(u.passwordHash)) return u;
        return null;
    }

    public boolean isUsernameTaken(String username) {
        return userDao.findByUsername(username) != null;
    }

    public long createUser(String username, String password, String fullName, String role) {
        String salt = SecurityUtils.generateSaltHex();
        String hash = SecurityUtils.hashPasswordHex(password, salt);
        User u = new User(username, hash, salt, fullName, role, System.currentTimeMillis());
        return userDao.insert(u);
    }

    public long createRequest(MaintenanceRequest request) {
        long id = requestDao.insert(request);
        historyDao.insert(new RequestHistory(id, request.requesterUserId, "", request.status, "Created", System.currentTimeMillis()));
        return id;
    }

    public void changeRequestStatus(long requestId, long changedByUserId, String newStatus, String comment) {
        MaintenanceRequest req = requestDao.findById(requestId);
        if (req == null) return;
        String old = req.status == null ? "" : req.status;
        req.status = newStatus;
        req.updatedAt = System.currentTimeMillis();
        requestDao.update(req);
        historyDao.insert(new RequestHistory(requestId, changedByUserId, old, newStatus, comment, System.currentTimeMillis()));
    }

    public MaintenanceRequest getRequestById(long id) {
        return requestDao.findById(id);
    }

    public LiveData<List<MaintenanceRequest>> getAllRequestsLive() { return requestDao.getAllLive(); }
    public LiveData<List<MaintenanceRequest>> getRequestsByRequester(long userId) { return requestDao.getByRequesterLive(userId); }
    public LiveData<List<MaintenanceRequest>> getRequestsByTech(long techId) { return requestDao.getByAssignedTechLive(techId); }
    public LiveData<List<RequestHistory>> getHistoryForRequest(long requestId) { return historyDao.getForRequestLive(requestId); }
    public void assignTechnician(long requestId, long techId, long assignedByUserId, String comment) {
        MaintenanceRequest req = requestDao.findById(requestId);
        if (req == null) return;
        String oldStatus = req.status;
        req.assignedTechId = techId;
        req.status = "ASSIGNED";
        req.updatedAt = System.currentTimeMillis();
        requestDao.update(req);
        historyDao.insert(new RequestHistory(requestId, assignedByUserId, oldStatus, "ASSIGNED", comment, System.currentTimeMillis()));
    }

    public List<User> getTechniciansSync() { return userDao.getTechnicians(); }
}
