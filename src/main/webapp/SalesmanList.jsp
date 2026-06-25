<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Vendedores</title></head>
<body>
  <h2>Lista de Vendedores</h2>
  <a href="salesman?action=new">Novo Vendedor</a> | <a href="index.jsp">Menu</a>
  <br/><br/>
  <table border="1" cellpadding="6">
    <tr><th>ID</th><th>Nome</th><th>Cidade</th><th>Comissão</th><th>Editar</th><th>Excluir</th></tr>
    <c:forEach var="s" items="${listSalesman}">
      <tr>
        <td>${s.salesmanId}</td>
        <td>${s.name}</td>
        <td>${s.city}</td>
        <td>${s.commission}</td>
        <td><a href="salesman?action=edit&id=${s.salesmanId}">Editar</a></td>
        <td><a href="salesman?action=delete&id=${s.salesmanId}"
               onclick="return confirm('Confirma exclusão?')">Excluir</a></td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>