package controller;

import dao.UserDao;
import util.PasswordUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        String hashedPassword = PasswordUtil.hashPassword(password);

        UserDao userDao = new UserDao();
        ResultSet rs = userDao.getUserByEmail(email);

        try {
            if (rs != null && rs.next()) {

                String dbPassword = rs.getString("password_hash");
                boolean verified = rs.getBoolean("email_verified");

                if (!verified) {
                    resp.getWriter().println("Please verify your email first.");
                    return;
                }

                if (dbPassword.equals(hashedPassword)) {

                    HttpSession session = req.getSession();
                    session.setAttribute("userEmail", email);

                    resp.sendRedirect(
                            req.getContextPath() + "/dashboard.jsp"
                    );
                } else {
                    resp.getWriter().println("Invalid credentials");
                }

            } else {
                resp.getWriter().println("User not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Server error");
        }
    }
}
