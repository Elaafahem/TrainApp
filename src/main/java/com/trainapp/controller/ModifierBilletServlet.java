package com.trainapp.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainapp.dao.BilletDAO;
import com.trainapp.model.Billet;
@WebServlet("/user/modifierBillet")
public class ModifierBilletServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int billetId = Integer.parseInt(request.getParameter("billetId"));
        String nouvelleClasse = request.getParameter("classe");
        String nouvellesPreferences = request.getParameter("preferences");

        BilletDAO billetDAO = new BilletDAO();
        Billet billet = billetDAO.getBilletById(billetId);
        billet.setClasse(nouvelleClasse);
        billet.setPreferences(nouvellesPreferences);
        billetDAO.updateBillet(billet);

        response.sendRedirect("mesBillets.jsp");
    }
}
