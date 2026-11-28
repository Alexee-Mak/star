<%@taglib uri="jakarta.tags.core" prefix="c"%>
<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Регистрация</title>
</head>
<body>
    <h2>Регистрация</h2>

    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>

    <form action="register.html" method="post">
        <p>
            <label>Логин:</label><br>
            <input type="text" name="login" required>
        </p>
        <p>
            <label>Пароль:</label><br>
            <input type="password" name="password" required>
        </p>
        <p>
            <label>Подтверждение пелменя:</label><br>
            <input type="password" name="confirmPassword" required>
        </p>
        <button type="submit">Зарегистрироваться ($100)</button>
    </form>

    <p>
        <a href="login.html">Уже есть аккаунт??? Войти</a>
    </p>
</body>
</html>