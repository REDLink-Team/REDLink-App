<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.util.List, ma.est.dons.model.Ville, ma.est.dons.model.GroupeSanguin,
            ma.est.dons.web.Html" %>
<h1>Nouvelle demande de sang</h1>
<form method="post" action="${pageContext.request.contextPath}/app/demandes/ajouter">
  <p>Nom du demandeur : <input type="text" name="nomDemandeur" required></p>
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
  <button type="submit">Chercher des donneurs</button>
</form>
