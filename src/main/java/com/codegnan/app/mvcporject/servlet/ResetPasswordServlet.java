package com.codegnan.app.mvcporject.servlet;

import com.codegnan.app.mvcporject.service.UserService;
import com.codegnan.app.mvcporject.service.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ResetPasswordServlet extends HttpServlet {

    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                req.getRequestDispatcher("/forgotPasswordForm.html");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int userId = Integer.parseInt(req.getParameter("uid"));
        String newLoginPassword = req.getParameter("newpass");

        boolean isNewPasswordUpdated =
                userService.resetPassword(userId, newLoginPassword);

        if (isNewPasswordUpdated) {
            RequestDispatcher dispatcher =
                    req.getRequestDispatcher("/passwordResetSuccess.jsp");
            dispatcher.forward(req, resp);
        } else {
            RequestDispatcher dispatcher =
                    req.getRequestDispatcher("/passwordResetFailure.jsp");
            dispatcher.forward(req, resp);
        }
    }
}