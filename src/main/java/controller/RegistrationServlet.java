package controller;

import java.io.IOException;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet("/RegisterServlet")
public class RegistrationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // Debugging
        System.out.println(username);
        System.out.println(email);
        System.out.println(password);
        System.out.println(role);

        // Validation
        if(username == null || email == null || 
           password == null || role == null ||
           username.isEmpty() || email.isEmpty() ||
           password.isEmpty() || role.isEmpty()) {

            response.getWriter().println("All fields are required");
            return;
        }

        User user = new User(
                username,
                email,
                password,
                role
        );

        UserDao dao = new UserDao();

        boolean status = dao.register(user);

        if(status) {

            System.out.println("Registration Success");

            response.sendRedirect("login.html");

        } else {

            System.out.println("Registration Failed");

            response.getWriter().println(
                "<h3 style='color:red'>Registration Failed</h3>"
            );
        }
    }
}