package com.trainapp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainapp.dao.TrajetDAO;
import com.trainapp.model.Trajet;

/**
 * Servlet implementation class RechercheTrajetServlet
 */
@WebServlet("/RechercheTrajetServlet")
public class RechercheTrajetServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RechercheTrajetServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 String depart = req.getParameter("depart");
		    String destination = req.getParameter("destination");
		    String dateStr = req.getParameter("date_depart");

		    java.sql.Date date = null;
		    if (dateStr != null && !dateStr.isEmpty()) {
		        date = java.sql.Date.valueOf(dateStr); // Conversion String -> Date SQL
		    }

		    TrajetDAO dao = new TrajetDAO();
		    List<Trajet> trajets;

		    if (date != null) {
		        trajets = dao.rechercherTrajetsParDateDepartDepartDestination(date, depart, destination);
		    } else {
		        trajets = dao.rechercherTrajets(depart, destination);
		    }

		    req.setAttribute("trajets", trajets);
		    req.getRequestDispatcher("/RechercheTrajet.jsp").forward(req, resp);
    }
}
