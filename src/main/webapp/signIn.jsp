<%@ page import="com.codegnan.app.mvcporject.entity.User" %>
<%@ page import="com.codegnan.app.mvcporject.service.UserService" %>
<%@ page import="com.codegnan.app.mvcporject.service.UserServiceImpl" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<%
    String username = request.getParameter("uname");
    String loginPassword = request.getParameter("lpass");

    UserService userService = new UserServiceImpl();
    User user = userService.signIn(username, loginPassword);
    if (user != null) {
%>
<h1>Welcome <%= user.getFirstName() %> <%= user.getLastName() %>!!!</h1>
<%
    } else {
%>
<h1>Invalid Access</h1>
<a href="userSignInForm.html">Try Again</a>
<%
    }
%>
</body>
</html>