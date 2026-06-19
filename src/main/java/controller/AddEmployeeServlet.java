package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String DB_URL =
            "jdbc:mysql://localhost:3306/employeedb";

    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String name = request.getParameter("name");
            String email = request.getParameter("email");
            double salary =
                    Double.parseDouble(
                            request.getParameter("salary"));

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn =
                    DriverManager.getConnection(
                            DB_URL,
                            DB_USER,
                            DB_PASS);

            String sql =
                    "INSERT INTO employee(name,email,salary) VALUES(?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setDouble(3, salary);

            int result = ps.executeUpdate();

            if(result > 0){
                out.println("Employee Added Successfully");
            }
            else{
                out.println("Insert Failed");
            }

            ps.close();
            conn.close();

        }
        catch(Exception e){

            out.println(e);

        }
    }
}