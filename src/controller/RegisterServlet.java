package controller;

import dao.UserDao;
import model.User;
import util.PasswordUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import dao.OtpDao;
import util.EmailUtil;
import util.OtpUtil;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String password = req.getParameter("password");

            System.out.println("REGISTER DEBUG: " + email);

            String hashedPassword = PasswordUtil.hashPassword(password);

            User user = new User(name, email, hashedPassword);
            UserDao userDao = new UserDao();

            boolean success = userDao.saveUser(user);
            System.out.println("REGISTER SAVE RESULT: " + success);

            if (success) {
                String otp = OtpUtil.generateOtp();
                System.out.println("OTP GENERATED: " + otp);

                OtpDao otpDao = new OtpDao();
                otpDao.saveOtp(email, otp);

                EmailUtil.sendOtpEmail(email, otp);

                resp.sendRedirect(
                        req.getContextPath() + "/verify-otp.html?email=" + email
                );
            } else {
                resp.sendRedirect(
                        req.getContextPath() + "/register-failed.html"
                );
            }

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 THIS WILL SHOW THE REAL ERROR
            resp.getWriter().println("Internal Server Error");
        }
    }



}
