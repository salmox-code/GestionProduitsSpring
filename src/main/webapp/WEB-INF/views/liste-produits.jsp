<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Produits</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background-color: #4CAF50; color: white; }
        .btn-add { background: green; color: white; padding: 10px; text-decoration: none; display: inline-block; margin-bottom: 20px; }
        .btn-edit { background: orange; color: white; padding: 5px 10px; text-decoration: none; }
        .btn-delete { background: red; color: white; padding: 5px 10px; text-decoration: none; }
        .user-info { background: #f0f0f0; padding: 10px; margin-bottom: 20px; border-radius: 5px; }
        .logout { float: right; }
    </style>
</head>
<body>
    <div class="user-info">
        <strong>Utilisateur :</strong> ${sessionScope.user}
        <strong> | Rôle :</strong> ${sessionScope.role}
        <a href="${pageContext.request.contextPath}/logout" class="logout">Déconnexion</a>
    </div>
    
    <h1>Gestion des Produits</h1>
    
    <c:if test="${sessionScope.role == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/produits/ajouter" class="btn-add">Ajouter un produit</a>
    </c:if>
    
    <c:if test="${not empty successMessage}">
        <div style="color: green">${successMessage}</div>
    </c:if>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Description</th>
                <th>Prix</th>
                <c:if test="${sessionScope.role == 'ADMIN'}">
                    <th>Actions</th>
                </c:if>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${produits}" var="p">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.nom}</td>
                    <td>${p.description}</td>
                    <td>${p.prix} €</td>
                    <c:if test="${sessionScope.role == 'ADMIN'}">
                        <td>
                            <a href="${pageContext.request.contextPath}/produits/modifier/${p.id}" class="btn-edit">Modifier</a>
                            <a href="${pageContext.request.contextPath}/produits/supprimer/${p.id}" class="btn-delete" onclick="return confirm('Confirmer ?')">Supprimer</a>
                        </td>
                    </c:if>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>