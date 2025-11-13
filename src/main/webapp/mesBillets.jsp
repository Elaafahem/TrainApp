<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Mes Billets</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h1>Mes Billets</h1>
<table>
    <tr><th>Trajet</th><th>Date</th><th>Classe</th><th>Actions</th></tr>
    <c:forEach items="${billets}" var="b">
        <tr>
            <td>${b.trajet.depart} - ${b.trajet.destination}</td>
            <td>${b.trajet.date_depart}</td>
            <td>${b.classe}</td>
            <td>
                <form action="user/modifierBillet" method="post">
                    <input type="hidden" name="billetId" value="${b.id}">
                    <select name="classe">
                        <option>1ère</option>
                        <option>2ème</option>
                        <option>économique</option>
                    </select>
                    <input type="text" name="preferences" placeholder="Préférences">
                    <button>Modifier</button>
                </form>
                <form action="user/demanderAnnulation" method="post">
                    <input type="hidden" name="billetId" value="${b.id}">
                    <button type="submit">Annuler</button>
                </form>
                <a href="user/telechargerBillet?billetId=${b.id}">Télécharger</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
