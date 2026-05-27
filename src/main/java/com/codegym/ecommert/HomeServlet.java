package com.codegym.ecommert;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "HomeServlet", urlPatterns = "/admin/*")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp) throws ServletException, IOException {
        // Lay url cua req -> xu ly nhieu request khac nhau cung method GET
        String url = req.getPathInfo();
        if (url == null) {
            url = "";
        }
        if (url.equals("/home")) {
            renderPageHome(req, resp);
        }
    }

    public static void renderPageHome(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pageTitle = "Home page";
        // set gia tri vao request -> gui sang jsp hien thi
        req.setAttribute("title", pageTitle);
        req.getRequestDispatcher("/WEB-INF/views/admin/home.jsp").forward(req, resp);
    }
}
