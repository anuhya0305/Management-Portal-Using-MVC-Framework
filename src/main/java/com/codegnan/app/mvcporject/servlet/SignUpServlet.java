package com.codegnan.app.mvcporject.servlet;

import com.codegnan.app.mvcporject.dto.CredentialsDto;
import com.codegnan.app.mvcporject.dto.UserDto;
import com.codegnan.app.mvcporject.service.UserService;
import com.codegnan.app.mvcporject.service.UserServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class SignUpServlet extends HttpServlet {
    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = req.getRequestDispatcher("userSignUpForm.html");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        RequestDispatcher dispatcher = null;

        String firstName = req.getParameter("fname");
        String lastName = req.getParameter("lname");
        String username = req.getParameter("uname");
        String loginPassword = req.getParameter("lpass");

        CredentialsDto credentialsDto = new CredentialsDto();
        credentialsDto.setUsername(username);
        credentialsDto.setLoginPassword(loginPassword);
        UserDto userDto = new UserDto();
        userDto.setFirstName(firstName);
        userDto.setLastName(lastName);

        boolean isSignUpSuccessful = userService.signUp(userDto, credentialsDto);
        if (isSignUpSuccessful) {
            dispatcher = req.getRequestDispatcher("/signUpSuccess.jsp");
        } else {
            dispatcher = req.getRequestDispatcher("/signUpFailure.jsp");
        }
        dispatcher.forward(req, resp);
    }
}