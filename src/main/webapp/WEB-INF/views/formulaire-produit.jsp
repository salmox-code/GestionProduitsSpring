<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulaire Produit</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input, textarea { width: 300px; padding: 8px; }
        button { background: green; color: white; padding: 10px 20px; border: none; cursor: pointer; }
        .error { color: red; font-size: 12px; }
    </style>
</head>
<body>
    <h1>${titre}</h1>
    
    <form action="${pageContext.request.contextPath}/produits/${titre == 'Ajouter un produit' ? 'ajouter' : 'modifier/'}${produit.id}" method="post">
        <div class="form-group">
            <label>Nom :</label>
            <input type="text" name="nom" value="${produit.nom}" required/>
        </div>
        
        <div class="form-group">
            <label>Description :</label>
            <textarea name="description">${produit.description}</textarea>
        </div>
        
        <div class="form-group">
            <label>Prix :</label>
            <input type="number" step="0.01" name="prix" value="${produit.prix}" required/>
        </div>
        
        <button type="submit">${titre == 'Ajouter un produit' ? 'Ajouter' : 'Modifier'}</button>
    </form>
    
    <br/>
    <a href="${pageContext.request.contextPath}/produits">Retour à la liste</a>
</body>
</html>