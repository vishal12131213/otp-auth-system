package dao;

import model.Otp;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class OtpDao {

    // Save OTP (used by registration & forgot password)
    public void saveOtp(String email, String otp) {

        String sql =
                "INSERT INTO otp_verification (email, otp, expiry_time, attempts) " +
                        "VALUES (?, ?, ?, 0)";

        LocalDateTime expiry = LocalDateTime.now().plusMinutes(5);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, otp);
            ps.setTimestamp(3, Timestamp.valueOf(expiry));
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch latest OTP (used by verify & reset password)
    public Otp getLatestOtp(String email) {

        String sql =
                "SELECT otp, expiry_time, attempts " +
                        "FROM otp_verification " +
                        "WHERE email = ? " +
                        "ORDER BY id DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Otp(
                        rs.getString("otp"),
                        rs.getTimestamp("expiry_time").toLocalDateTime(),
                        rs.getInt("attempts")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Increment attempts on wrong OTP
    public void incrementAttempts(String email) {

        String sql =
                "UPDATE otp_verification " +
                        "SET attempts = attempts + 1 " +
                        "WHERE email = ? " +
                        "ORDER BY id DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
