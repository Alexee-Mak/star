<%@page isErrorPage="true" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ошибка</title>
</head>
<body>

    <h2>Произошла ошибка</h2>

    <c:choose>
        <c:when test="${not empty pageContext.exception and pageContext.exception['class'].name.contains('SQL')}">
            <p>
                <strong>Ошибка работы с базой данных</strong><br>
                Пожалуйста, обратитесь к системному администратору.
            </p>
        </c:when>
        <c:when test="${not empty pageContext.exception}">
            <p>
                <strong>Внутренняя ошибка сервера</strong><br>
                Произошёл сбой при обработке запроса. Попробуйте позже.
            </p>
        </c:when>
        <c:otherwise>
            <p>
                <strong>Непредвиденная ошибка приложения</strong><br>
                Пожалуйста, попробуйте позже или обратитесь к администратору.
            </p>
        </c:otherwise>
    </c:choose>

    <p>
        <a href="${pageContext.request.contextPath}/secure/projects.html">Вернуться на главную</a>
    </p>

</body>
</html>