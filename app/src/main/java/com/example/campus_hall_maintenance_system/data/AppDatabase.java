package com.example.campus_hall_maintenance_system.data;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.Executors;

@Database(entities = {User.class, MaintenanceRequest.class, RequestHistory.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract UserDao userDao();
    public abstract RequestDao requestDao();
    public abstract RequestHistoryDao requestHistoryDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class, "campus_maintenance_db")
                            .build();

                    // Safely prepopulate sample data on background thread if not present
                    final AppDatabase dbInstance = INSTANCE;
                    Executors.newSingleThreadExecutor().execute(() -> {
                        try {
                            UserDao userDao = dbInstance.userDao();
                            // check if admin exists
                            User admin = userDao.findByUsername("admin");
                            if (admin == null) {
                                long now = System.currentTimeMillis();
                                String[] usernames = {"admin", "student1", "student2", "tech1", "tech2"};
                                String[] roles = {"ADMIN", "STUDENT", "STUDENT", "TECHNICIAN", "TECHNICIAN"};
                                String[] pw = {"admin123", "student123", "student123", "tech123", "tech123"};

                                for (int i = 0; i < usernames.length; i++) {
                                    String salt = SecurityUtils.generateSaltHex();
                                    String hash = SecurityUtils.hashPasswordHex(pw[i], salt);
                                    User u = new User(usernames[i], hash, salt, usernames[i], roles[i], now);
                                    userDao.insert(u);
                                }

                                RequestDao requestDao = dbInstance.requestDao();
                                RequestHistoryDao historyDao = dbInstance.requestHistoryDao();

                                User s1 = userDao.findByUsername("student1");
                                User s2 = userDao.findByUsername("student2");
                                User t1 = userDao.findByUsername("tech1");

                                if (s1 != null) {
                                    MaintenanceRequest r1 = new MaintenanceRequest(s1.id, "Maple Hall", "101", "Electrical", "Light flickering", "HIGH", "PENDING", null, now, now);
                                    long rid = requestDao.insert(r1);
                                    historyDao.insert(new RequestHistory(rid, s1.id, "", "PENDING", "Request created", now));
                                }

                                if (s2 != null && t1 != null) {
                                    MaintenanceRequest r2 = new MaintenanceRequest(s2.id, "Oak Hall", "210", "Plumbing", "Leak under sink", "MED", "ASSIGNED", t1.id, now, now);
                                    long rid2 = requestDao.insert(r2);
                                    historyDao.insert(new RequestHistory(rid2, s2.id, "", "ASSIGNED", "Admin assigned to tech1 (sample)", now));
                                }
                            }
                        } catch (Exception ex) {
                            Log.e("AppDatabase", "Error prepopulating DB", ex);
                        }
                    });
                }
            }
        }
        return INSTANCE;
    }
}
