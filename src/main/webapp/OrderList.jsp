<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Ordens de Venda</title></head>
<body>
  <h2>Lista de Ordens de Venda</h2>
  <a href="order?action=new">Nova Ordem</a> | <a href="index.jsp">Menu</a>
  <br/><br/>
  <table border="1" cellpadding="6">
    <tr><th>Nº Ordem</th><th>Valor (R$)</th><th>Data</th><th>ID Cliente</th><th>ID Vendedor</th><th>Editar</th><th>Excluir</th></tr>
    <c:forEach var="o" items="${listOrder}">
      <tr>
        <td>${o.ordNo}</td>
        <td>${o.purchAmt}</td>
        <td>${o.ordDate}</td>
        <td>${o.customerId}</td>
        <td>${o.salesmanId}</td>
        <td><a href="order?action=edit&id=${o.ordNo}">Editar</a></td>
        <td><a href="order?action=delete&id=${o.ordNo}"
               onclick="return confirm('Confirma exclusão?')">Excluir</a></td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>