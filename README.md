# Vehicle Service Booking System (Final Practical Exam – Fall 2026, Section C)

A desktop JavaFX 25 application built without Maven or Gradle to manage vehicle service appointments with MySQL (JDBC) and background multithreading (`Runnable`).

## Project Structure
- `src/application/MainApp.java` – JavaFX UI (`BorderPane` + `GridPane` + `TableView`), event handlers, and input validation.
- `src/application/ServiceBooking.java` – Data model for service booking records.
- `src/application/DatabaseHelper.java` – JDBC connection, `PreparedStatement` INSERT/SELECT, and `try-with-resources` cleanup.
- `src/application/BookingDatabaseTask.java` – Separate `Runnable` class executing database operations on a background thread and updating UI safely via `Platform.runLater()`.
- `sql/setup_database.sql` – MySQL database and table creation script.

## Prerequisites
- **JDK 25** (Compiler compliance level set to 25)
- **JavaFX 25 SDK** (configured manually)
- **MySQL Server** and **MySQL Connector/J** JDBC driver JAR
- **Eclipse IDE** (or IntelliJ IDEA)

## Setup Instructions
1. **Create the Database:**
   - Open MySQL Workbench (or MySQL CLI) and run `sql/setup_database.sql` to create `vehicle_service_db` and the `service_booking` table.
2. **Configure Database Credentials:**
   - Open `src/application/DatabaseHelper.java`.
   - Update `URL`, `USER`, and `PASSWORD` with your local MySQL credentials (passwords are intentionally omitted from this repository).
3. **Configure Libraries in Eclipse:**
   - Right-click the project -> `Build Path` -> `Configure Build Path` -> `Libraries` -> `Classpath` -> `Add External JARs...`
   - Add all `.jar` files from the JavaFX 25 SDK `lib` folder and the MySQL Connector/J `.jar` file.
4. **Configure VM Arguments & Run:**
   - Right-click `MainApp.java` -> `Run As` -> `Run Configurations...` -> `Arguments` tab.
   - Add the following to **VM arguments** (replace the path with your local JavaFX 25 SDK path):
     ```text
     --module-path "PATH_TO_JAVAFX_25_SDK/lib" --add-modules javafx.controls,javafx.fxml
     ```
   - Click **Apply** and **Run**.