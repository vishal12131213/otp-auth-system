package controller;

import dao.OtpDao;
import util.EmailUtil;
import util.OtpUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String email = req.getParameter("email");

        String otp = OtpUtil.generateOtp();
        OtpDao otpDao = new OtpDao();
        otpDao.saveOtp(email, otp);

        EmailUtil.sendOtpEmail(email, otp);

        resp.sendRedirect(
                req.getContextPath() + "/reset-password.html?email=" + email
        );
    }
}
