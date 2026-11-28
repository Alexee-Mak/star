<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Редактирование программиста</title>
</head>
<body>

    <h2>
        <c:choose>
            <c:when test="${not empty programmer}">Редактирование программиста</c:when>
            <c:otherwise>Новый программист</c:otherwise>
        </c:choose>
    </h2>

    <form action="programmerSave.html" method="post">
        <c:if test="${not empty programmer}">
            <input type="hidden" name="id" value="${programmer.id}">
        </c:if>

        <c:if test="${not empty presetProjectId}">
            <input type="hidden" name="redirectProjectId" value="${presetProjectId}">
        </c:if>

        <p>
            <label>Проект:</label><br>
            <select name="projectId">
                <option value="">-- Без проекта --</option>
                <c:forEach var="proj" items="${projects}">
                    <option value="${proj.id}"
                        <c:if test="${programmer.projectId == proj.id or presetProjectId == proj.id}">selected</c:if>>
                        ${proj.name}
                    </option>
                </c:forEach>
            </select>
        </p>

        <p>
            <label>Фамилия:</label><br>
            <input type="text" name="lastName" value="${programmer.lastName}" required>
        </p>

        <p>
            <label>Имя:</label><br>
            <input type="text" name="firstName" value="${programmer.firstName}" required>
        </p>

        <p>
            <label>Отчество:</label><br>
            <input type="text" name="middleName" value="${programmer.middleName}">
        </p>

        <p>
            <label>Должность:</label><br>
            <input type="text" name="prRole" value="${programmer.prRole}" required>
        </p>

        <p>
            <label>Дата начала работы на проекте:</label><br>
            <input type="date" name="startDate" value="${programmer.startDate}" required>
        </p>

        <p>
            <label>Дата окончания работы на проекте:</label><br>
            <input type="date" name="endDate" value="${programmer.endDate}" required>
        </p>

        <p>
            <label>Почасовая ставка (руб/час):</label><br>
            <input type="number" step="0.01" name="money" value="${programmer.money}" required>
        </p>

        <p>
            <label>
                <input type="checkbox" name="fullTime" <c:if test="${programmer.fullTime}">checked</c:if>>
                Полный рабочий день (8 часов)
            </label>
            (если не отмечено — неполный день, 4 часа)
        </p>

        <p>
            <button type="submit">Сохранить</button>
            <c:choose>
                <c:when test="${not empty presetProjectId}">
                    <a href="programmers.html?projectId=${presetProjectId}">Отмена</a>
                </c:when>
                <c:otherwise>
                    <a href="programmers.html">Отмена</a>
                </c:otherwise>
            </c:choose>
        </p>
    </form>

</body>
</html>