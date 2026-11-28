<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактирование проекта</title>
</head>
<body>

    <h2>
        <c:choose>
            <c:when test="${not empty project}">Редактирование проекта</c:when>
            <c:otherwise>Новый проект</c:otherwise>
        </c:choose>
    </h2>

    <form action="projectSave.html" method="post">
        <c:if test="${not empty project}">
            <input type="hidden" name="id" value="${project.id}">
        </c:if>

        <p>
            <label>Название проекта:</label><br>
            <input type="text" name="name" value="${project.name}" required>
        </p>

        <p>
            <label>Заказчик:</label><br>
            <input type="text" name="customer" value="${project.customer}" required>
        </p>

        <p>
            <label>Дата рождения:</label><br>
            <input type="date" name="startDate" value="${project.startDate}" required>
        </p>

        <p>
            <label>Дата окончания:</label><br>
            <input type="date" name="endDate" value="${project.endDate}" required>
        </p>

        <p>
            <button type="submit">Сохранить</button>
            <a href="projects.html">Отмена</a>
        </p>
    </form>

</body>
</html>