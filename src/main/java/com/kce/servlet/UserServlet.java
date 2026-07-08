package com.kce.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();
        String userName = "User";

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("UserName".equals(c.getName())) {
                    userName = c.getValue();
                    break;
                }
            }
        }

        out.println("<html>");
        out.println("<head><title>User Page</title></head>");
        out.println("<body>");
        out.println("<center>");
        out.println("<h1>WELCOME " + userName + "</h1>");
        out.println("</center>");
        out.println("</body>");
        out.println("</html>");
    }
}