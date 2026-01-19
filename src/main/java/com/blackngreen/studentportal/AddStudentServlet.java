package com.blackngreen.studentportal;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet to add a new student.
 */

@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {

    private static final String CONTENT_TYPE_HTML = "text/html";

    private static final String INPUT_NAME = "name";
    private static final String INPUT_EMAIL = "email";
    private static final String INPUT_COURSE = "course";
    private static final String REQUIRED_BREAK = "' required><br><br>";


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {

        response.setContentType(CONTENT_TYPE_HTML);

        try {
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Add Student</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<header>");
            out.println("<h1>Harry Potter is a good film</h1>");
            out.println("<nav>");
            out.println("<ul>");
            out.println("<li><a href='index.html'>Home</a></li>");
            out.println("<li><a href='students'>Student List</a></li>");
            out.println("<li><a href='add-student'>Add Student</a></li>");
            out.println("</ul>");
            out.println("</nav>");
            out.println("</header>");

            out.println("<main>");
            out.println("<h2>Add Student</h2>");

            out.println("<form method='post' action='add-student'>");

            out.println("<label>Name:</label>");
            out.println("<input type='text' name='" + INPUT_NAME + REQUIRED_BREAK);

            out.println("<label>Email:</label>");
            out.println("<input type='email' name='" + INPUT_EMAIL + REQUIRED_BREAK);

            out.println("<label>Course:</label>");
            out.println("<input type='text' name='" + INPUT_COURSE + REQUIRED_BREAK);

            out.println("<button type='submit'>Add Student</button>");
            out.println("</form>");

            out.println("</main>");

            out.println("<footer>");
            out.println("<p>&copy; 2026 Student Portal</p>");
            out.println("</footer>");

            out.println("</body>");
            out.println("</html>");

        } catch (IOException exception) {
            try {
                response.sendError(
                        HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Unable to load add student page"
                );
            } catch (IOException ignored) {
                // Response already committed
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {

        String name = request.getParameter(INPUT_NAME);
        String email = request.getParameter(INPUT_EMAIL);
        String course = request.getParameter(INPUT_COURSE);

        if (isInvalid(name, email, course)) {
            try {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "All fields are required"
                );
            } catch (IOException ignored) {
                // Ignore if response cannot be written
            }
            return;
        }

        Student student = new Student(name, email, course);
        StudentService.addStudent(student);

        try {
            response.sendRedirect("students");
        } catch (IOException ignored) {
            // Ignore redirect failure
        }
    }

    private boolean isInvalid(String name, String email, String course) {
        return name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || course == null || course.trim().isEmpty();
    }
}
