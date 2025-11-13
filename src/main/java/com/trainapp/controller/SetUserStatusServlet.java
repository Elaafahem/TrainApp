package com.trainapp.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainapp.dao.Userdao;
@WebServlet("/admin/setUserStatus")
public class SetUserStatusServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int userId = Integer.parseInt(request.getParameter("userId"));
        boolean isActive = Boolean.parseBoolean(request.getParameter("isActive"));

        Userdao userDAO = new Userdao();
        userDAO.setUserStatus(userId, isActive);

        response.sendRedirect("listeUtilisateurs.jsp");
    }
}
