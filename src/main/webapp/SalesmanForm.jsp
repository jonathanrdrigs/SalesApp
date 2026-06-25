<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Vendedor</title></head>
<body>
  <h2><c:if test="${salesman != null}">Editar</c:if><c:if test="${salesman == null}">Novo</c:if> Vendedor</h2>
  <form action="salesman" method="post">
    <input type="hidden" name="action" value="<c:if test='${salesman != null}'>update</c:if><c:if test='${salesman == null}'>insert</c:if>"/>
    <c:if test="${salesman != null}">
      <input type="hidden" name="id" value="${salesman.salesmanId}"/>
    </c:if>
    <table>
      <tr><td>Nome:</td><td><input type="text" name="name" value="${salesman.name}"/></td></tr>
      <tr><td>Cidade:</td><td><input type="text" name="city" value="${salesman.city}"/></td></tr>
      <tr><td>Comissão:</td><td><input type="text" name="commission" value="${salesman.commission}"/></td></tr>
      <tr><td colspan="2"><input type="submit" value="Salvar"/></td></tr>
    </table>
  </form>
  <a href="salesman">Voltar</a>
</body>
</html>