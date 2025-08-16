package webapplication;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/submitData")
public class SubmitDataServlet extends HttpServlet {
    private Properties dbProperties;

    @Override
    public void init() throws ServletException {
        dbProperties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("app.properties")) {
            if (input == null) {
                throw new ServletException("app.properties file not found in classpath");
            }
            dbProperties.load(input);
        } catch (IOException e) {
            throw new ServletException("Failed to load database properties", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String agrNr = request.getParameter("agr_Nr");
        String firstName = request.getParameter("FirstName");
        String lastName = request.getParameter("LastName");

        String dbUrl = dbProperties.getProperty("db.url");
        String dbUser = dbProperties.getProperty("db.username");
        String dbPass = dbProperties.getProperty("db.password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPass);

            String query = "INSERT INTO AGREEMENTS (agr_Nr, FirstName, LastName) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, agrNr);
            stmt.setString(2, firstName);
            stmt.setString(3, lastName);
            stmt.executeUpdate();

            response.getWriter().println("Data submitted successfully!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
