package com.trainapp.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainapp.dao.BilletDAO;


@WebServlet("/user/demanderAnnulation")
public class DemanderAnnulationServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int billetId = Integer.parseInt(request.getParameter("billetId"));
        BilletDAO billetDAO = new BilletDAO();
        billetDAO.demanderAnnulation(billetId);
        response.sendRedirect("mesBillets.jsp");
    }
}
