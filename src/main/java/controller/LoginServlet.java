package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Is annotation ki wajah se web.xml me mapping ki zarurat nahi padti
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // HTML Form se data fetch karna
        String uname = request.getParameter("username");
        String upass = request.getParameter("password");
        
        // Validation Logic (Aap admin aur admin123 daal kar test kar sakte hain)
        if ("admin".equals(uname) && "admin123".equals(upass)) {
            
            // Login Successful: Session create karna aur username save karna
            HttpSession session = request.getSession();
            session.setAttribute("user", uname);
            
            // Dashboard/Welcome page par bhej dena
            response.sendRedirect("WelcomeServlet");
            
        } else {
            // Login Fail: Error message dikhana aur login page dobara load karna
            out.println("<h3 style='color:red; text-align:center;'>Invalid Username or Password!</h3>");
            request.getRequestDispatcher("login.html").include(request, response);
        }
    }
}