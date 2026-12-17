package application;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    private TextField customerIdField;
    private TextField customerNameField;
    private TextField phoneField;
    private TextField vehicleRegField;
    private TextField vehicleModelField;
    private ComboBox<String> serviceTypeBox;
    private DatePicker appointmentDatePicker;
    private ComboBox<String> appointmentTimeBox;

    private Button bookButton;
    private Button viewButton;
    private TableView<ServiceBooking> bookingTable;
    private Label statusLabel;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));

        Label titleLabel = new Label("Vehicle Service Booking System");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        HBox topBox = new HBox(titleLabel);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(0, 0, 15, 0));
        root.setTop(topBox);

        GridPane formGrid = createBookingForm();
        bookButton = new Button("Book Service");
        viewButton = new Button("View Bookings");
        bookButton.setPrefWidth(130);
        viewButton.setPrefWidth(130);

        HBox buttonBox = new HBox(10, bookButton, viewButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        buttonBox.setPadding(new Insets(10, 0, 0, 0));

        VBox leftPane = new VBox(12, new Label("New Service Booking"), formGrid, buttonBox);
        leftPane.setPadding(new Insets(0, 15, 0, 0));
        leftPane.setPrefWidth(360);
        leftPane.getChildren().get(0).setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        root.setLeft(leftPane);

        bookingTable = createBookingTable();
        VBox centerPane = new VBox(8, new Label("Saved Service Bookings"), bookingTable);
        centerPane.getChildren().get(0).setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        root.setCenter(centerPane);

        statusLabel = new Label("Ready. Enter booking details or click 'View Bookings'.");
        statusLabel.setWrapText(true);
        statusLabel.setStyle("-fx-text-fill: #333333; -fx-font-weight: bold;");
        HBox bottomBox = new HBox(statusLabel);
        bottomBox.setPadding(new Insets(12, 0, 0, 0));
        root.setBottom(bottomBox);

        bookButton.setOnAction(event -> handleBookService());
        viewButton.setOnAction(event -> handleViewBookings());

        Scene scene = new Scene(root, 1180, 600);
        primaryStage.setTitle("Vehicle Service Booking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private GridPane createBookingForm() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        customerIdField = new TextField();
        customerIdField.setPromptText("e.g. CUST001");

        customerNameField = new TextField();
        customerNameField.setPromptText("e.g. John Doe");

        phoneField = new TextField();
        phoneField.setPromptText("e.g. 416-555-0199");

        vehicleRegField = new TextField();
        vehicleRegField.setPromptText("e.g. ABCD-123");

        vehicleModelField = new TextField();
        vehicleModelField.setPromptText("e.g. Toyota Camry 2023");

        serviceTypeBox = new ComboBox<>();
        serviceTypeBox.getItems().addAll(
            "Oil Change",
            "Tire Service",
            "Brake Inspection",
            "General Maintenance"
        );
        serviceTypeBox.setPromptText("Select service type");
        serviceTypeBox.setMaxWidth(Double.MAX_VALUE);

        appointmentDatePicker = new DatePicker();
        appointmentDatePicker.setPromptText("Select appointment date");
        appointmentDatePicker.setMaxWidth(Double.MAX_VALUE);

        appointmentTimeBox = new ComboBox<>();
        appointmentTimeBox.getItems().addAll(
            "09:00", "10:00", "11:00", "12:00",
            "13:00", "14:00", "15:00", "16:00", "17:00"
        );
        appointmentTimeBox.setEditable(true); 
        appointmentTimeBox.setPromptText("HH:mm (e.g. 10:30)");
        appointmentTimeBox.setMaxWidth(Double.MAX_VALUE);

        grid.add(new Label("Customer ID:"), 0, 0);
        grid.add(customerIdField, 1, 0);

        grid.add(new Label("Customer Name:"), 0, 1);
        grid.add(customerNameField, 1, 1);

        grid.add(new Label("Phone Number:"), 0, 2);
        grid.add(phoneField, 1, 2);

        grid.add(new Label("Vehicle Reg #:"), 0, 3);
        grid.add(vehicleRegField, 1, 3);

        grid.add(new Label("Make & Model:"), 0, 4);
        grid.add(vehicleModelField, 1, 4);

        grid.add(new Label("Service Type:"), 0, 5);
        grid.add(serviceTypeBox, 1, 5);

        grid.add(new Label("Appointment Date:"), 0, 6);
        grid.add(appointmentDatePicker, 1, 6);

        grid.add(new Label("Appointment Time:"), 0, 7);
        grid.add(appointmentTimeBox, 1, 7);

        return grid;
    }

    private TableView<ServiceBooking> createBookingTable() {
        TableView<ServiceBooking> table = new TableView<>();
        table.setPlaceholder(new Label("Click 'View Bookings' to load saved records."));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        TableColumn<ServiceBooking, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getBookingId()));
        idCol.setMaxWidth(60);

        TableColumn<ServiceBooking, String> custIdCol = new TableColumn<>("Customer ID");
        custIdCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomerId()));

        TableColumn<ServiceBooking, String> custNameCol = new TableColumn<>("Customer Name");
        custNameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCustomerName()));

        TableColumn<ServiceBooking, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhoneNumber()));

        TableColumn<ServiceBooking, String> regCol = new TableColumn<>("Vehicle Reg #");
        regCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getVehicleRegistration()));

        TableColumn<ServiceBooking, String> modelCol = new TableColumn<>("Make & Model");
        modelCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getVehicleModel()));

        TableColumn<ServiceBooking, String> serviceCol = new TableColumn<>("Service Type");
        serviceCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getServiceType()));

        TableColumn<ServiceBooking, LocalDate> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getAppointmentDate()));

        TableColumn<ServiceBooking, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAppointmentTime()));

        table.getColumns().addAll(
            idCol, custIdCol, custNameCol, phoneCol,
            regCol, modelCol, serviceCol, dateCol, timeCol
        );
        table.setPrefHeight(480);

        return table;
    }

    private void handleBookService() {
        try {
            String customerId = customerIdField.getText().trim();
            String customerName = customerNameField.getText().trim();
            String phone = phoneField.getText().trim();
            String vehicleReg = vehicleRegField.getText().trim().toUpperCase();
            String vehicleModel = vehicleModelField.getText().trim();
            String serviceType = serviceTypeBox.getValue();

            if (customerId.isEmpty() || customerName.isEmpty() || phone.isEmpty()
                    || vehicleReg.isEmpty() || vehicleModel.isEmpty()
                    || serviceType == null || serviceType.isBlank()) {
                showError("All fields are required. Please complete every field before booking.");
                return;
            }

            if (customerId.length() > 20) {
                showError("Customer ID must be 20 characters or fewer.");
                return;
            }

            String digitsOnly = phone.replaceAll("\\D", "");
            if (!phone.matches("^[+]?[0-9\\s\\-()]{7,20}$")
                    || digitsOnly.length() < 7 || digitsOnly.length() > 15) {
                showError("Invalid phone number. Use 7-15 digits (e.g. 416-555-0199).");
                return;
            }

            if (!vehicleReg.matches("^[A-Za-z0-9\\s-]{2,20}$")
                    || !vehicleReg.matches(".*[A-Za-z0-9].*")) {
                showError("Invalid vehicle registration number. Use 2-20 letters/numbers (e.g. ABCD-123).");
                return;
            }

            LocalDate appointmentDate = appointmentDatePicker.getValue();
            String rawDateText = appointmentDatePicker.getEditor().getText().trim();
            if (!rawDateText.isEmpty()) {
                try {
                    appointmentDate = appointmentDatePicker.getConverter().fromString(rawDateText);
                    appointmentDatePicker.setValue(appointmentDate);
                } catch (DateTimeParseException | IllegalArgumentException ex) {
                    showError("Invalid appointment date format. Please pick a valid date.");
                    return;
                }
            }
            if (appointmentDate == null) {
                showError("Please select an appointment date.");
                return;
            }
            if (appointmentDate.isBefore(LocalDate.now())) {
                showError("Appointment date cannot be earlier than today (" + LocalDate.now() + ").");
                return;
            }

            String appointmentTime = appointmentTimeBox.getEditor().getText() != null
                    ? appointmentTimeBox.getEditor().getText().trim()
                    : "";
            if (appointmentTime.isEmpty() && appointmentTimeBox.getValue() != null) {
                appointmentTime = appointmentTimeBox.getValue().trim();
            }
            if (appointmentTime.isEmpty()) {
                showError("Please select or enter an appointment time.");
                return;
            }
            if (!appointmentTime.matches("^(?:[01]?\\d|2[0-3]):[0-5]\\d$")) {
                showError("Invalid appointment time. Use 24-hour HH:mm format (e.g. 09:30 or 14:00).");
                return;
            }

            ServiceBooking booking = new ServiceBooking(
                customerId, customerName, phone, vehicleReg,
                vehicleModel, serviceType, appointmentDate, appointmentTime
            );

            setBusyState("Saving service booking in background...");
            BookingDatabaseTask insertTask = new BookingDatabaseTask(
                booking, statusLabel, bookButton, viewButton, this::clearForm
            );
            Thread insertThread = new Thread(insertTask);
            insertThread.setDaemon(true);
            insertThread.start(); 

        } catch (Exception ex) {
            showError("Unexpected error while submitting booking: " + ex.getMessage());
        }
    }

    private void handleViewBookings() {
        try {
            setBusyState("Loading bookings from database...");
            BookingDatabaseTask selectTask = new BookingDatabaseTask(
                bookingTable, statusLabel, bookButton, viewButton
            );
            Thread selectThread = new Thread(selectTask);
            selectThread.setDaemon(true);
            selectThread.start();
        } catch (Exception ex) {
            showError("Unexpected error while loading bookings: " + ex.getMessage());
        }
    }

    private void setBusyState(String message) {
        bookButton.setDisable(true);
        viewButton.setDisable(true);
        statusLabel.setStyle("-fx-text-fill: #0055aa; -fx-font-weight: bold;");
        statusLabel.setText(message);
    }

    private void showError(String message) {
        statusLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        statusLabel.setText(message);
    }

    private void clearForm() {
        customerIdField.clear();
        customerNameField.clear();
        phoneField.clear();
        vehicleRegField.clear();
        vehicleModelField.clear();
        serviceTypeBox.setValue(null);
        appointmentDatePicker.setValue(null);
        appointmentDatePicker.getEditor().clear();
        appointmentTimeBox.setValue(null);
        appointmentTimeBox.getEditor().clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}