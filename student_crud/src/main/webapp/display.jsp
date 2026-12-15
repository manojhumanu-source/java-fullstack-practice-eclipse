<%@ page import="java.util.List" %>
<%@ page import="com.jsp.entity.Student" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Details</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 30px; }
        h2 { text-align: center; color: #333; }
        table { width: 80%; margin: 30px auto; border-collapse: collapse; background-color: white; }
        th, td { padding: 12px; text-align: center; border: 1px solid #ddd; }
        th { background-color: #2563eb; color: white; }
        tr:hover { background-color: #f1f5f9; }
        .edit-btn { background-color: #16a34a; color: white; padding: 7px 12px; text-decoration: none; border-radius: 4px; }
        .delete-btn { background-color: #dc2626; color: white; padding: 7px 12px; border: none; border-radius: 4px; cursor: pointer; }
        .add-btn { display: block; width: 140px; margin: 20px auto; padding: 10px; text-align: center; background-color: #2563eb; color: white; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
    <h2>Student Details</h2>
    <a href="/student_crud/ins" class="add-btn">Add Student</a>
    <% List<Student> students = (List<Student>) request.getAttribute("s"); %>
    <table>
        <tr><th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>Actions</th></tr>
        <% if (students != null) { for (Student student : students) { %>
        <tr>
            <td><%= student.getId() %></td>
            <td><%= student.getName() %></td>
            <td><%= student.getEmail() %></td>
            <td><%= student.getCourse() %></td>
            <td>
                <a class="edit-btn" href="/student_crud/edit/<%= student.getId() %>">Edit</a>
                <form action="/student_crud/delete/<%= student.getId() %>" method="post" style="display:inline;">
                    <button type="submit" class="delete-btn">Delete</button>
                </form>
            </td>
        </tr>
        <% } } %>
    </table>
</body>
</html>
