<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Choix du Voyage Suivant</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f2f2;
            padding: 30px;
            color: #333;
        }
        h3 {
            color: #004d99;
        }
        form {
            background: white;
            padding: 20px;
            margin-bottom: 30px;
            border-radius: 8px;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
            max-width: 400px;
        }
        label {
            display: block;
            margin-top: 15px;
            font-weight: bold;
        }
        input[type="text"], input[type="date"], select {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 4px;
            border: 1px solid #ccc;
            box-sizing: border-box;
        }
        input[type="submit"] {
            margin-top: 20px;
            background-color: #007acc;
            color: white;
            border: none;
            padding: 12px 20px;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
            transition: background-color 0.3s ease;
        }
        input[type="submit"]:hover {
            background-color: #005f99;
        }
        hr {
            margin: 40px 0;
            border: none;
            border-top: 1px solid #ccc;
        }
    </style>
</head>
<body>

<h3>Souhaitez-vous réserver un autre voyage depuis la destination actuelle ?</h3>

<%
    String departSession = "";
    if (session != null && session.getAttribute("destination") != null) {
        departSession = session.getAttribute("destination").toString();
    }
%>

<form action="RechercheTrajetServlet" method="post">
    <input type="hidden" name="depart" value="<%= departSession %>">

    <label>Nouvelle destination :</label>
    <input type="text" name="destination" required>

    <label>Date :</label>
    <input type="date" name="date_depart" required>

    <input type="submit" value="Rechercher un autre trajet">
</form>

<hr>

<h3>Ou bien, finalisez votre réservation :</h3>

<form action="RedirectToPaiementServlet" method="post">
    <input type="submit" value="Passer au Paiement">
</form>

</body>
</html>
