package com.trainapp.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SelectionVoyageServlet")
public class SelectionVoyageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SelectionVoyageServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String trajetId = req.getParameter("trajetId");
        String classe = req.getParameter("classe");
        String[] preferences = req.getParameterValues("preferences");

        // Sauvegarder en session
        HttpSession session = req.getSession();
        session.setAttribute("trajetId", trajetId);
        session.setAttribute("classe", classe);
        session.setAttribute("preferences", preferences);

        // Rediriger vers la page suivante
        req.getRequestDispatcher("/ChoixVoyageSuivant.jsp").forward(req, resp);
    }
}
