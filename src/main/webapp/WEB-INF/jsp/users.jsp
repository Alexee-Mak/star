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
    <title>Управление пользователями (реально, без шуток)</title>
</head>
<body>

    <p>
        <strong>Пользователь:</strong> ${sessionScope.user.login} (${sessionScope.user.role})
        <a href="${pageContext.request.contextPath}/logout.html">Выйти</a>
    </p>

    <h2>Управление пользователями</h2>

    <p>
        <a href="projects.html">Назад к проектам</a>
    </p>

    <table>
        <tr>
            <th>ID</th>
            <th>Логин</th>
            <th>Роль</th>
            <th>Действия</th>
        </tr>

        <c:forEach var="u" items="${users}">
            <tr>
                <td>${u.id}</td>
                <td>${u.login}</td>
                <td>
                    <form method="post" action="users.html" style="display: inline;">
                        <input type="hidden" name="action" value="updateRole">
                        <input type="hidden" name="userId" value="${u.id}">
                        <select name="role" onchange="this.form.submit()">
                            <option value="USER" ${u.role == 'USER' ? 'selected' : ''}>USER</option>
                            <option value="MANAGER" ${u.role == 'MANAGER' ? 'selected' : ''}>MANAGER</option>
                            <option value="ADMIN" ${u.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
                        </select>
                    </form>
                </td>
                <td>
                    <c:if test="${u.id != sessionScope.user.id}">
                        <form method="post" action="users.html" onsubmit="return confirm('Удалить пользователя ${u.login}?');" style="display: inline;">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="userId" value="${u.id}">
                            <button type="submit">Удалить</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty users}">
            <tr>
                <td colspan="4">Нет пользователей</td>
            </tr>
        </c:if>
    </table>

</body>
</html>