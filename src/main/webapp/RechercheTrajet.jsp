<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.trainapp.model.Trajet" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultats de la recherche de trajets</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

    <h2 class="mb-4 text-center">Recherche de Trajet</h2>

    <!-- Formulaire de recherche -->
    <form method="post" action="RechercheTrajetServlet" class="mb-5">
        <div class="row g-3 justify-content-center">
            <div class="col-md-3">
                <label for="depart" class="form-label">Départ :</label>
                <input type="text" id="depart" name="depart" class="form-control" required>
            </div>

            <div class="col-md-3">
                <label for="destination" class="form-label">Destination :</label>
                <input type="text" id="destination" name="destination" class="form-control" required>
            </div>

            <div class="col-md-3">
                <label for="date_depart" class="form-label">Date :</label>
                <input type="date" id="date_depart" name="date_depart" class="form-control" required>
            </div>

            <div class="col-md-2 d-flex align-items-end">
                <button type="submit" class="btn btn-primary w-100">Rechercher</button>
            </div>
        </div>
    </form>

    <%
        List<Trajet> trajets = (List<Trajet>) request.getAttribute("trajets");

        if (trajets != null) {
            if (!trajets.isEmpty()) {
    %>
        <h3 class="mb-3">Résultats de la recherche :</h3>
        <div class="table-responsive">
            <table class="table table-striped table-bordered align-middle">
                <thead class="table-primary text-center">
                    <tr>
                        <th>Date</th>
                        <th>Heure départ</th>
                        <th>Heure arrivée</th>
                        <th>Durée</th>
                        <th>Prix (€)</th>
                        <th>Places disponibles</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    for (Trajet t : trajets) {
                        long dureeMillis = t.getHeure_arrivee().getTime() - t.getHeure_depart().getTime();
                        long minutes = dureeMillis / (1000 * 60);
                        long heures = minutes / 60;
                        minutes = minutes % 60;
                %>
                    <tr>
                        <td class="text-center"><%= t.getDate_depart() %></td>
                        <td class="text-center"><%= t.getHeure_depart() %></td>
                        <td class="text-center"><%= t.getHeure_arrivee() %></td>
                        <td class="text-center"><%= heures %>h <%= minutes %>m</td>
                        <td class="text-end"><%= String.format("%.2f", t.getPrix()) %> €</td>
                        <td class="text-center"><%= t.getPlaces_disponibles() %></td>
                        <td class="text-center">
                            <form action="SelectionVoyage.jsp" method="post" class="m-0 p-0">
                                <input type="hidden" name="trajetId" value="<%= t.getId() %>">
                                <input type="hidden" name="depart" value="<%= t.getDepart() %>">
                                <input type="hidden" name="destination" value="<%= t.getDestination() %>">
                                <input type="hidden" name="date_depart" value="<%= t.getDate_depart() %>">
                                <button type="submit" class="btn btn-success btn-sm">Réserver</button>
                            </form>
                        </td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    <%
            } else {
    %>
        <div class="alert alert-warning text-center" role="alert">
            Aucun trajet trouvé pour cette recherche.
        </div>
    <%
            }
        }
    %>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
