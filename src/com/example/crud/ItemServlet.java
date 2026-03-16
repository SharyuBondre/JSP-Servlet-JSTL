package com.example.crud;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class ItemServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                request.getRequestDispatcher("index.jsp").forward(request, response);
                break;
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("item", ItemRepository.findById(id));
                request.getRequestDispatcher("edit.jsp").forward(request, response);
                break;
            case "delete":
                ItemRepository.delete(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect("items");
                break;
            default:
                request.setAttribute("items", ItemRepository.findAll());
                request.getRequestDispatcher("list.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("create".equals(action)) {
            ItemRepository.add(request.getParameter("name"));
        } else if ("update".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            ItemRepository.update(id, request.getParameter("name"));
        }
        response.sendRedirect("items");
    }
}