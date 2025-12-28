package controller;

import dao.OtpDao;
import model.Otp;
import util.DBConnection;
import util.PasswordUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

@WebServlet("/reset-password")
public class ResetPasswordServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String email = req.getParameter("email");
        String userOtp = req.getParameter("otp");
        String newPassword = req.getParameter("password");

        OtpDao otpDao = new OtpDao();
        Otp otp = otpDao.getLatestOtp(email);

        if (otp == null) {
            resp.sendRedirect(req.getContextPath() +
                    "/messages/error.html?msg=OTP not found");
            return;
        }

        if (otp.getAttempts() >= 3) {
            resp.sendRedirect(req.getContextPath() +
                    "/messages/error.html?msg=Too many attempts. OTP blocked");
            return;
        }

        if (LocalDateTime.now().isAfter(otp.getExpiryTime())) {
            resp.sendRedirect(req.getContextPath() +
                    "/messages/error.html?msg=OTP expired");
            return;
        }

        if (!otp.getOtp().equals(userOtp)) {
            otpDao.incrementAttempts(email);
            resp.sendRedirect(req.getContextPath() +
                    "/messages/error.html?msg=Invalid OTP");
            return;
        }

        try {
            String hashedPassword = PasswordUtil.hashPassword(newPassword);

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE users SET password_hash = ? WHERE email = ?"
            );
            ps.setString(1, hashedPassword);
            ps.setString(2, email);
            ps.executeUpdate();

            resp.sendRedirect(req.getContextPath() +
                    "/messages/success.html?msg=Password reset successful");

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Server error");
        }
    }
}
