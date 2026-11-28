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
    <title>Проекты</title>
</head>
<body>

    <p>
        <strong>Пользователь:</strong> ${sessionScope.user.login} (${sessionScope.user.role})
        <a href="${pageContext.request.contextPath}/logout.html">Выйти</a>
    </p>

    <h2>Список проектов</h2>

    <p>
        <c:if test="${sessionScope.user.role == 'MANAGER' }">
            <a href="projectEdit.html">+ Добавить проект</a>
        </c:if>
        </p>
<p>
        <c:if test="${sessionScope.user.role == 'ADMIN'}">
            <a href="users.html">Управление пользователями</a>
        </c:if>
        </p>
<p>
        <a href="programmers.html">Программисты</a>
    </p>

    <form method="post" action="projectDelete.html" onsubmit="return confirm('Удалить выбранные проекты?');">
        <table>
            <tr>
                <c:if test="${sessionScope.user.role == 'MANAGER' }">
                    <th>Выбрать</th>
                </c:if>
                <th>ID</th>
                <th>Название проекта</th>
                <th>Заказчик</th>
                <th>Кол-во программистов</th>
                <th>Дата начала</th>
                <th>Дата окончания</th>
                <c:if test="${sessionScope.user.role == 'MANAGER' }">
                    <th>Действия</th>
                </c:if>
            </tr>

            <c:forEach var="project" items="${projects}">
                <tr>
                    <c:if test="${sessionScope.user.role == 'MANAGER' }">
                        <td><input type="checkbox" name="id" value="${project.id}"></td>
                    </c:if>
                    <td>${project.id}</td>
                    <td><a href="programmers.html?projectId=${project.id}">${project.name}</a></td>
                    <td>${project.customer}</td>
                    <td>${project.programmersCount}</td>
                    <td>${project.startDate}</td>
                    <td>${project.endDate}</td>
                    <c:if test="${sessionScope.user.role == 'MANAGER' }">
                        <td><a href="projectEdit.html?id=${project.id}">Редактировать</a></td>
                    </c:if>
                </tr>
            </c:forEach>

            <c:if test="${empty projects}">
                <tr>
                    <td colspan="8">Нет проектов</td>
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