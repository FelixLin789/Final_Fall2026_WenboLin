package application;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/vehicle_service_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void insertBooking(ServiceBooking booking) throws SQLException {
        String sql = "INSERT INTO service_booking " +
                     "(customer_id, customer_name, phone_number, vehicle_registration, " +
                     "vehicle_model, service_type, appointment_date, appointment_time) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, booking.getCustomerId());
            pstmt.setString(2, booking.getCustomerName());
            pstmt.setString(3, booking.getPhoneNumber());
            pstmt.setString(4, booking.getVehicleRegistration());
            pstmt.setString(5, booking.getVehicleModel());
            pstmt.setString(6, booking.getServiceType());
            pstmt.setDate(7, Date.valueOf(booking.getAppointmentDate()));
            pstmt.setString(8, booking.getAppointmentTime());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected == 0) {
                throw new SQLException("Failed to insert booking record.");
            }
        }
    }

    public static List<ServiceBooking> getAllBookings() throws SQLException {
        List<ServiceBooking> bookings = new ArrayList<>();
        String sql = "SELECT booking_id, customer_id, customer_name, phone_number, " +
                     "vehicle_registration, vehicle_model, service_type, " +
                     "appointment_date, appointment_time " +
                     "FROM service_booking ORDER BY booking_id DESC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Date sqlDate = rs.getDate("appointment_date");
                LocalDate appointmentDate = (sqlDate != null) ? sqlDate.toLocalDate() : null;

                bookings.add(new ServiceBooking(
                    rs.getInt("booking_id"),
                    rs.getString("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("vehicle_registration"),
                    rs.getString("vehicle_model"),
                    rs.getString("service_type"),
                    appointmentDate,
                    rs.getString("appointment_time")
                ));
            }
        }
        return bookings;
    }
}