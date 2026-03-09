# EmployeeApp (modified)

This Android app was modified to use a local model named `Person` (not `Employee`) and to perform CRUD operations against the sample Spring Boot backend in `empl/`.

Quick notes to run and test:

- Make sure your MySQL server is running and the Spring Boot backend (`empl/sbemplms`) is started as described in the project root instructions.
- The mobile app uses `RetrofitClient.BASE_URL` (see `app/src/main/java/com/gabriel/employeeapp/di/RetrofitClient.kt`). Update the IP address there to point to the machine where the Spring Boot app is running (for emulator you can use the host IP or `10.0.2.2` for the Android emulator on many setups).

Build and install (from Windows/Gradle wrapper shown in the original instructions):

```
./gradlew :app:installDebug
```

If you use Android Studio, open this folder as a project and run on an emulator or device.

What changed here:
- `app/src/main/java/com/gabriel/employeeapp/data/model/Person.kt` - new model (not Employee)
- `app/src/main/java/com/gabriel/employeeapp/data/remote/EmployeeApi.kt` - renamed in-place to provide `PersonApi` with CRUD endpoints mapped to the sample backend paths
- `app/src/main/java/com/gabriel/employeeapp/data/repository/EmployeeRepositoryImpl.kt` - now implements `PersonRepository` functions
- `app/src/main/java/com/gabriel/employeeapp/EmployeeViewModel.kt` - replaced with `PersonViewModel` implementation (file kept name)
- `app/src/main/java/com/gabriel/employeeapp/MainActivity.kt` - Compose UI updated to list/create/update/delete `Person` records

If you want, I can run a quick Gradle assemble to verify compilation (I will only run the module build). Do you want me to try building the Android module now?
