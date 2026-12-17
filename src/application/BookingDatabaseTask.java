package application;

import java.sql.SQLException;
import java.util.List;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class BookingDatabaseTask implements Runnable {

    public enum Operation {
        INSERT, SELECT
    }

    private final Operation operation;
    private final ServiceBooking booking;
    private final TableView<ServiceBooking> bookingTable;
    private final Label statusLabel;
    private final Button bookButton;
    private final Button viewButton;
    private final Runnable onInsertSuccess;

    public BookingDatabaseTask(ServiceBooking booking, Label statusLabel,
                               Button bookButton, Button viewButton, Runnable onInsertSuccess) {
        this.operation = Operation.INSERT;
        this.booking = booking;
        this.bookingTable = null;
        this.statusLabel = statusLabel;
        this.bookButton = bookButton;
        this.viewButton = viewButton;
        this.onInsertSuccess = onInsertSuccess;
    }

    public BookingDatabaseTask(TableView<ServiceBooking> bookingTable, Label statusLabel,
                               Button bookButton, Button viewButton) {
        this.operation = Operation.SELECT;
        this.booking = null;
        this.bookingTable = bookingTable;
        this.statusLabel = statusLabel;
        this.bookButton = bookButton;
        this.viewButton = viewButton;
        this.onInsertSuccess = null;
    }

    @Override
    public void run() {
        try {
            if (operation == Operation.INSERT) {
                DatabaseHelper.insertBooking(booking);
                Platform.runLater(() -> {
                    statusLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                    statusLabel.setText("Service booking saved successfully for " + booking.getCustomerName() + ".");
                    if (onInsertSuccess != null) {
                        onInsertSuccess.run();
                    }
                });
            } else if (operation == Operation.SELECT) {
                List<ServiceBooking> bookings = DatabaseHelper.getAllBookings();
                Platform.runLater(() -> {
                    bookingTable.setItems(FXCollections.observableArrayList(bookings));
                    statusLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                    if (bookings.isEmpty()) {
                        statusLabel.setText("No service bookings found in the database.");
                    } else {
                        statusLabel.setText("Loaded " + bookings.size() + " service booking(s).");
                    }
                });
            }
        } catch (SQLException e) {
            String sqlState = e.getSQLState();
            String errorPrefix = (sqlState != null && sqlState.startsWith("08"))
                    ? "Database connection failed: "
                    : "Database error during " + operation + ": ";

            Platform.runLater(() -> {
                statusLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                statusLabel.setText(errorPrefix + e.getMessage());
            });
        } catch (Exception e) {
            Platform.runLater(() -> {
                statusLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                statusLabel.setText("Unexpected error: " + e.getMessage());
            });
        } finally {
            Platform.runLater(() -> {
                if (bookButton != null) bookButton.setDisable(false);
                if (viewButton != null) viewButton.setDisable(false);
            });
        }
    }
}