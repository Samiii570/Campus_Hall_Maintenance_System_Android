package com.example.campus_hall_maintenance_system.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.campus_hall_maintenance_system.data.AppRepository;
import com.example.campus_hall_maintenance_system.data.User;

public class LoginViewModel extends AndroidViewModel {
    private final AppRepository repo;
    private final MutableLiveData<User> currentUser = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();

    public LoginViewModel(@NonNull Application application) {
        super(application);
        repo = new AppRepository(application.getApplicationContext());
    }

    public LiveData<User> getCurrentUser() { return currentUser; }
    public LiveData<String> getError() { return error; }

    public void login(String username, String password) {
        // Simple blocking auth on background thread
        new Thread(() -> {
            User u = repo.authenticate(username, password);
            if (u != null) currentUser.postValue(u);
            else error.postValue("Invalid credentials");
        }).start();
    }
}
