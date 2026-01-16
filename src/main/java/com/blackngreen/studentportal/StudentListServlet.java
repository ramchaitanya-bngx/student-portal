package com.blackngreen.studentportal;


import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Servlet to display the list of students.
 */
@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private static final String CONTENT_TYPE_HTML = "text/html";

    private static final String TD_OPEN = "<td>";
    private static final String TD_CLOSE = "</td>";
    private static final String TR_OPEN = "<tr>";
    private static final String TR_CLOSE = "</tr>";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) {

        response.setContentType(CONTENT_TYPE_HTML);

        try {
            PrintWriter out = response.getWriter();
            List<Student> students = StudentService.getAllStudents();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Student List</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<header>");
            out.println("<h1>Student Portal</h1>");
            out.println("<nav>");
            out.println("<ul>");
            out.println("<li><a href='index.html'>Home</a></li>");
            out.println("<li><a href='students'>Student List</a></li>");
            out.println("<li><a href='add-student'>Add Student</a></li>");
            out.println("</ul>");
            out.println("</nav>");
            out.println("</header>");

            out.println("<main>");
            out.println("<h2>Student List</h2>");

            if (students.isEmpty()) {
                out.println("<p>No students available.</p>");
            } else {
                out.println("<table>");
                out.println(TR_OPEN);
                out.println("<th>ID</th>");
                out.println("<th>Name</th>");
                out.println("<th>Email</th>");
                out.println("<th>Course</th>");
                out.println(TR_CLOSE);

                for (Student student : students) {
                    out.println(TR_OPEN);
                    out.println(TD_OPEN + student.getId() + TD_CLOSE);
                    out.println(TD_OPEN + student.getName() + TD_CLOSE);
                    out.println(TD_OPEN + student.getEmail() + TD_CLOSE);
                    out.println(TD_OPEN + student.getCourse() + TD_CLOSE);
                    out.println(TR_CLOSE);
                }

                out.println("</table>");
            }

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
                        "Unable to generate student list"
                );
            } catch (IOException ignored) {
                // Response already committed or cannot be written
                // Intentionally ignored
            }
        }
    }
}
