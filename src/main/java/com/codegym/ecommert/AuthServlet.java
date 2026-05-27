package com.codegym.ecommert;

import jakarta.servlet.RequestDispatcher;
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
            renderPageLogin(req, resp);
        }else if (url.equals("/register")) {
            renderPageRegister(req, resp);
        }
        // Viet response

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // xu ly request url: /auth/login - method: POST
        String url = req.getPathInfo();
        if (url == null) {
            url = "";
        }
        if (url.equals("/login")) {
            handlerSubmitLogin(req, resp);
        } else if (url.equals("/register")) {

        }

    }

    private static void handlerSubmitLogin(HttpServletRequest req, HttpServletResponse response) {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        try {
            if (email.equals("admin@gmail.com") && password.equals("123456")) {
                response.sendRedirect("/admin/home");
            }else {
                response.sendRedirect("/auth/login?error=true");
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

    }


    private static void renderPageRegister(HttpServletRequest req,HttpServletResponse resp) {
        // req -> can dua xuong jsp -> jsp se xu ly va tra ve response
        try {
            RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/register.jsp");
            rd.forward(req, resp);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void renderPageLogin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/login.jsp");
            rd.forward(req, resp);
        }catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void destroy() {
        super.destroy();
    }
}
