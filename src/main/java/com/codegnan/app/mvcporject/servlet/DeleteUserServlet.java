package com.codegnan.app.mvcporject.servlet;

import com.codegnan.app.mvcporject.service.UserService;
import com.codegnan.app.mvcporject.service.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DeleteUserServlet extends HttpServlet {

    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                req.getRequestDispatcher("/deleteUserForm.html");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int userId = Integer.parseInt(req.getParameter("userid"));

        boolean isUserDeleted = userService.deleteUser(userId);

        if (isUserDeleted) {
            req.getRequestDispatcher("/deleteUserSuccess.jsp")
                    .forward(req, resp);
        } else {
            req.getRequestDispatcher("/deleteUserFailure.jsp")
                    .forward(req, resp);
        }
    }
}