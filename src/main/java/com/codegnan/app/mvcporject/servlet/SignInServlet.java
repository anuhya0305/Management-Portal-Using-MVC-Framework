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

public class SignInServlet extends HttpServlet {

    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                req.getRequestDispatcher("/userSignInForm.html");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("uname");
        String loginPassword = req.getParameter("lpass");

        User user = userService.signIn(username, loginPassword);

        if (user != null) {
            req.setAttribute("user", user);
            req.getRequestDispatcher("/signUpSuccess.jsp")
                    .forward(req, resp);
        } else {
            req.getRequestDispatcher("/userSignInForm.jsp")
                    .forward(req, resp);
        }
    }
}