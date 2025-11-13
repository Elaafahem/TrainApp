<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Effectuer un Paiement</title></head>
<body>
    <h2>Effectuer un paiement</h2>
    <form method="post" action="ajouterPaiement">
        Montant : <input type="number" name="montant" step="0.01" required /><br>
        <button type="submit">Payer</button>
    </form>
</body>
</html>
