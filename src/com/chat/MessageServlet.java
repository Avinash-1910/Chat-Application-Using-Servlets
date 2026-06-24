package com.chat;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.*;

public class MessageServlet extends HttpServlet {

    private static final List<String> messages =
            Collections.synchronizedList(new ArrayList<>());

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String user =
                (String) request.getSession()
                        .getAttribute("user");

        String msg = request.getParameter("message");

        if (user != null &&
                msg != null &&
                !msg.trim().isEmpty()) {

            messages.add(user + ": " + msg.trim());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        PrintWriter out = response.getWriter();

        synchronized (messages) {
            for (String message : messages) {
                out.println(message);
            }
        }
    }
}