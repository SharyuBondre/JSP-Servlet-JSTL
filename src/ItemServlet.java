package com.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;

public class ItemServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        // Create a sample list of items
        List<String> items = new ArrayList<>();
        items.add("Laptop");
        items.add("Smartphone");
        items.add("Headphones");
        items.add("Keyboard");

        // Set attribute to forward to JSP
        request.setAttribute("itemList", items);

        // Forward to JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("items.jsp");
        dispatcher.forward(request, response);
    }
}
