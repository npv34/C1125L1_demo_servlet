package com.codegym.ecommert;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "AuthServlet", value = "/auth/*")
public class AuthServlet extends HttpServlet {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("AuthServlet init\n");
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp) throws ServletException, IOException {
        // Lay url cua req -> xu ly nhieu request khac nhau cung method GET
        String url = req.getPathInfo();
        if (url == null) {
            url = "";
        }
        if (url.equals("/login")) {
            resp.setContentType("text/html");
            renderPageLogin(resp);
        }else if (url.equals("/register")) {
            renderPageRegister(resp);
        }
        // Viet response

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // xu ly request url: /auth/login - method: POST
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        System.out.printf("Username: %s, Password: %s\n", username, password);
    }

    private static void renderPageRegister(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter printWriter = resp.getWriter();
        printWriter.write("Register page");
        printWriter.write("<form action=\"/auth/register\" method=\"post\">");
        printWriter.write("<input type=\"text\" name=\"username\" placeholder=\"Username\">");
        printWriter.write("<input type=\"password\" name=\"password\" placeholder=\"Password\">");
        printWriter.write("<button type=\"submit\">Register</button>");
        printWriter.write("<a href=\"/auth/login\">Login</a>");
        printWriter.write("</form>");
        printWriter.close();
    }

    private static void renderPageLogin(HttpServletResponse resp) throws IOException {
        PrintWriter printWriter = resp.getWriter();
        printWriter.write("Login page");
        printWriter.write("<form action=\"/auth/login\" method=\"post\">");
        printWriter.write("<input type=\"text\" name=\"username\" placeholder=\"Username\">");
        printWriter.write("<input type=\"password\" name=\"password\" placeholder=\"Password\">");
        printWriter.write("<button type=\"submit\">Login</button>");
        printWriter.write("<a href=\"/auth/register\">Register</a>");
        printWriter.write("</form>");
        printWriter.close();
    }


    @Override
    public void destroy() {
        super.destroy();
    }
}
