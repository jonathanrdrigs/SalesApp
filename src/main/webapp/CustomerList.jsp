<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Clientes</title></head>
<body>
  <h2>Lista de Clientes</h2>
  <a href="customer?action=new">Novo Cliente</a> | <a href="index.jsp">Menu</a>
  <br/><br/>
  <table border="1" cellpadding="6">
    <tr><th>ID</th><th>Nome</th><th>Cidade</th><th>Grade</th><th>ID Vendedor</th><th>Editar</th><th>Excluir</th></tr>
    <c:forEach var="c" items="${listCustomer}">
      <tr>
        <td>${c.customerId}</td>
        <td>${c.custName}</td>
        <td>${c.city}</td>
        <td>${c.grade}</td>
        <td>${c.salesmanId}</td>
        <td><a href="customer?action=edit&id=${c.customerId}">Editar</a></td>
        <td><a href="customer?action=delete&id=${c.customerId}"
               onclick="return confirm('Confirma exclusão?')">Excluir</a></td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>