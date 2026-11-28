<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<style>
    TABLE {
        border-collapse: collapse;
    }
    TH, TD {
        border: 1px solid black;
        padding: 5px 10px;
    }
</style>
    <meta charset="UTF-8">
    <title>Программисты</title>
</head>
<body>

    <p>
        <strong>Пользователь:</strong> ${sessionScope.user.login} (${sessionScope.user.role})
        <a href="${pageContext.request.contextPath}/logout.html">Выйти</a>
    </p>

    <h2>
        Список программистов
        <c:if test="${not empty projectId}">
            проекта #${projectId}
        </c:if>
    </h2>

    <p>
        <a href="projects.html">Проекторы</a>
</p>
<p>
        <c:if test="${sessionScope.user.role == 'MANAGER'}">
            <c:choose>
                <c:when test="${not empty projectId}">
                    <a href="programmerEdit.html?projectId=${projectId}">+ Добавить программиста в этот проект</a>
                </c:when>
                <c:otherwise>
                    <a href="programmerEdit.html">+ Добавить программиста</a>
                </c:otherwise>
            </c:choose>
        </c:if>
    </p>

    <form method="post" action="programmerDelete.html" onsubmit="return confirm('Удалить выбранных программистов?');">
        <c:if test="${not empty projectId}">
            <input type="hidden" name="projectId" value="${projectId}">
        </c:if>

        <table>
            <tr>
                <c:if test="${sessionScope.user.role == 'MANAGER'}">
                    <th>Выбрать</th>
                </c:if>
                <th>ID</th>
                <th>Фамилия</th>
                <th>Имя</th>
                <th>Отчество</th>
                <th>Должность</th>
                <th>Проект</th>
                <th>Дата начала</th>
                <th>Дата окончания</th>
                <th>Ставка (руб/час)</th>
                <th>Занятость</th>
                <th>Зарплата (с налогами)</th>
                <c:if test="${sessionScope.user.role == 'MANAGER'}">
                    <th>Действия</th>
                </c:if>
            </tr>

            <c:forEach var="p" items="${programmers}">
                <tr>
                    <c:if test="${sessionScope.user.role == 'MANAGER' }">
                        <td><input type="checkbox" name="id" value="${p.id}"></td>
                    </c:if>
                    <td>${p.id}</td>
                    <td>${p.lastName}</td>
                    <td>${p.firstName}</td>
                    <td>${p.middleName}</td>
                    <td>${p.prRole}</td>
                    <td>${p.projectName}</td>
                    <td>${p.startDate}</td>
                    <td>${p.endDate}</td>
                    <td>${p.money}</td>
                    <td>${p.fullTime ? 'полный день' : 'неполный день'}</td>
                    <td><strong>${p.totalSalary}</strong> руб.</td>
                    <c:if test="${sessionScope.user.role == 'MANAGER' }">
                        <td><a href="programmerEdit.html?id=${p.id}">Редактировать</a></td>
                    </c:if>
                </tr>
            </c:forEach>

            <c:if test="${empty programmers}">
                <tr>
                    <td colspan="13">Нет программистов</td>
                </tr>
            </c:if>
        </table>

        <c:if test="${sessionScope.user.role == 'MANAGER' }">
            <p>
                <button type="submit" onclick="return confirm('Вы уверены, что хотите удалить выбранные проекты?');">Удалить выбранные</button>
            </p>
        </c:if>
    </form>

    <script>
        function toggleAll(source) {
            var checkboxes = document.querySelectorAll('input[name="id"]');
            for (var i = 0; i < checkboxes.length; i++) {
                if (checkboxes[i] != source) {
                    checkboxes[i].checked = source.checked;
                }
            }
        }


    </script>
</body>
</html>