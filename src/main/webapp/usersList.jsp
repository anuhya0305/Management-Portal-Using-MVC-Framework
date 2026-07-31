<%@ page import="com.codegnan.app.mvcporject.entity.Credentials" %>
<%@ page import="com.codegnan.app.mvcporject.entity.User" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<%
    List<User> usersList = (List)session.getAttribute("USERSLIST");
%>

<h1>Users List</h1>
<table border="1" width="100%">
    <tr>
        <th>User ID</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th>Username</th>
        <th>Login Password</th>
    </tr>

    <%
        for (User user : usersList) {
            Credentials credentials = user.getCredentials();
    %>
    <tr>
        <td><%= user.getUserId() %>
        </td>
        <td><%= user.getFirstName() %>
        </td>
        <td><%= user.getLastName() %>
        </td>
        <td><%= credentials.getUsername() %>
        </td>
        <td><%= credentials.getLoginPassword() %>
        </td>
    </tr>
    <%
        }
    %>

</table>
</body>
</html>