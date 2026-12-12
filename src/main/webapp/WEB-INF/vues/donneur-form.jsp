<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.util.List, ma.est.dons.model.Ville, ma.est.dons.model.GroupeSanguin,
            ma.est.dons.web.Html" %>
<h1>Nouveau donneur</h1>
<form method="post" action="${pageContext.request.contextPath}/app/donneurs/ajouter">
  <p>Nom : <input type="text" name="nom" required></p>
  <p>Téléphone : <input type="text" name="telephone" required></p>
  <p>Groupe :
    <select name="groupe">
    <% for (GroupeSanguin g : GroupeSanguin.values()) { %>
      <option value="<%= g.getLibelle() %>"><%= g.getLibelle() %></option>
    <% } %>
    </select>
  </p>
  <p>Ville :
    <select name="villeId">
    <% for (Ville v : (List<Ville>) request.getAttribute("villes")) { %>
      <option value="<%= v.getId() %>"><%= Html.echapper(v.getNom()) %></option>
    <% } %>
    </select>
  </p>
  <button type="submit">Enregistrer</button>
</form>
<a href="${pageContext.request.contextPath}/app/donneurs">Retour</a>
