Campus Hall Maintenance — Android

Overview
This is a minimal offline-only Android app demonstrating MVVM + Room with local authentication and role-based dashboards (Student, Admin, Technician).

Quick start
1. Open the project in Android Studio (open the repository root).
2. Let Android Studio sync Gradle and install dependencies.
3. Run the app on an emulator or device.

Sample credentials (pre-inserted on first run)
- admin / admin123 (ADMIN)
- student1 / student123 (STUDENT)
- student2 / student123 (STUDENT)
- tech1 / tech123 (TECHNICIAN)
- tech2 / tech123 (TECHNICIAN)

Notes
- Passwords are stored as SHA-256(salt + password) with per-user salt.
- Database is auto-populated with sample users and a couple of sample requests on first run.
- To reset the DB: uninstall app or clear app data from Android Settings.

Files added
- Java Room entities and DAOs under `app/src/main/java/com/example/campus_hall_maintenance_system/data`
- Repository and ViewModels under `.../data` and `.../viewmodel`
- Activities (Login, Student/Admin/Technician dashboards, submit & detail) under `app/src/main/java/com/example/campus_hall_maintenance_system`

Next steps
- Add full admin assign/reject UI, form validation improvements, unit tests, and Espresso tests.
