package com.trainapp.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainapp.dao.TrajetDAO;
import com.trainapp.model.Trajet;

@WebServlet("/modifierTrajet")
public class ModifierTrajetServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String depart = request.getParameter("depart");
        String arrivee = request.getParameter("arrivee");
        double prix = Double.parseDouble(request.getParameter("prix"));

        Trajet t = new Trajet();
        TrajetDAO.updateTrajet(t);

        response.sendRedirect("listerTrajets");
    }
}