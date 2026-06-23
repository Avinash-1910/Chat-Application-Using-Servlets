package com.chat;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class MessageServlet extends HttpServlet {

    private static List<String> messages = new ArrayList<>();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String user =
                (String) request.getSession().getAttribute("user");

        String msg = request.getParameter("message");

        if (user != null &&
                msg != null &&
                !msg.trim().isEmpty()) {

            messages.add(user + ": " + msg);
        }
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        PrintWriter out = response.getWriter();

        for (String m : messages) {
            out.println(m);
        }
    }
}