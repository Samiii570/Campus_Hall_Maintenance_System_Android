package com.example.campus_hall_maintenance_system.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.campus_hall_maintenance_system.data.AppRepository;

public class RegisterViewModel extends AndroidViewModel {
    private final AppRepository repo;
    private final MutableLiveData<Boolean> registrationSuccess = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();

    public RegisterViewModel(@NonNull Application application) {
        super(application);
        repo = new AppRepository(application.getApplicationContext());
    }

    public LiveData<Boolean> getRegistrationSuccess() { return registrationSuccess; }
    public LiveData<String> getError() { return error; }

    public void register(String fullName, String username, String password, String role) {
        new Thread(() -> {
            if (repo.isUsernameTaken(username)) {
                error.postValue("Username already taken");
                return;
            }
            long id = repo.createUser(username, password, fullName, role);
            if (id > 0) {
                registrationSuccess.postValue(true);
            } else {
                error.postValue("Registration failed");
            }
        }).start();
    }
}
