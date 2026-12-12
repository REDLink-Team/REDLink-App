<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
    import="java.util.List, ma.est.dons.model.Donneur, ma.est.dons.web.Html" %>
<h1>Donneurs éligibles</h1>
<table border="1">
<% for (Donneur d : (List<Donneur>) request.getAttribute("donneurs")) { %>
  <tr>
    <td><%= Html.echapper(d.getNom()) %></td>
    <td><%= Html.echapper(d.getTelephone()) %></td>
    <td><%= d.getGroupe().getLibelle() %></td>
    <td><%= Html.echapper(d.getVille().getNom()) %></td>
    <td>
      <form method="post"
            action="${pageContext.request.contextPath}/app/dons/ajouter">
        <input type="hidden" name="donneurId" value="<%= d.getId() %>">
        <button>A donné</button>
      </form>
    </td>
  </tr>
<% } %>
</table>
<a href="${pageContext.request.contextPath}/app/demandes/nouvelle">Nouvelle demande</a>
