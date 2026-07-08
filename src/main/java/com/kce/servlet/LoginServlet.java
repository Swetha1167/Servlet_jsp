package com.kce.servlet;


import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userName = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("pass");

        if ("Administrator@kce.ac.in".equals(email)) {

            RequestDispatcher rd = request.getRequestDispatcher("/AdminServlet");
            rd.forward(request, response);

        } else {

            Cookie cookie = new Cookie("UserName", email.split("@")[0]);
            cookie.setMaxAge(60 * 60); // 1 hour
            response.addCookie(cookie);

            RequestDispatcher rd = request.getRequestDispatcher("/UserServlet");
            rd.forward(request, response);
        }
    }
}