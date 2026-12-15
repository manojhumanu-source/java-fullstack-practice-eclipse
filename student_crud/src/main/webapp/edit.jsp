<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
<style>
    body { font-family: Arial, sans-serif; background-color: #f4f6f9; margin: 0; padding: 40px; }
    h2 { text-align: center; color: #2563eb; }
    form { width: 350px; margin: 30px auto; padding: 25px; background: white; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
    input { width: 100%; padding: 10px; margin: 8px 0 15px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 5px; }
    input[type="submit"] { background-color: #2563eb; color: white; border: none; cursor: pointer; font-weight: bold; }
</style>
</head>
<body>
    <h2>Edit Student</h2>
    <form action="/student_crud/update" method="post">
        Id:
        <input type="hidden" name="id" value="${s.id}">
        Name:
        <input type="text" name="name" value="${s.name}" required>
        Email:
        <input type="email" name="email" value="${s.email}" required>
        Course:
        <input type="text" name="course" value="${s.course}" required>
        <input type="submit" value="Update">
    </form>
</body>
</html>
