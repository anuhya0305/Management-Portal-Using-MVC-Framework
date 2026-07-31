package com.codegnan.app.mvcporject.servlet;

import com.codegnan.app.mvcporject.entity.User;
import com.codegnan.app.mvcporject.service.UserService;
import com.codegnan.app.mvcporject.service.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class UsersListServlet extends HttpServlet {
    UserService userService = new UserServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<User> usersList = userService.getUsersList();

        req.getSession().setAttribute("USERSLIST", usersList);

        RequestDispatcher dispatcher = req.getRequestDispatcher("usersList.jsp");
        dispatcher.forward(req, resp);
    }
}