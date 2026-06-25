<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Ordem de Venda</title></head>
<body>
  <h2><c:if test="${order != null}">Editar</c:if><c:if test="${order == null}">Nova</c:if> Ordem de Venda</h2>
  <form action="order" method="post">
    <input type="hidden" name="action" value="<c:if test='${order != null}'>update</c:if><c:if test='${order == null}'>insert</c:if>"/>
    <c:if test="${order != null}">
      <input type="hidden" name="id" value="${order.ordNo}"/>
    </c:if>
    <table>
      <tr><td>Valor (R$):</td><td><input type="number" step="0.01" name="purchAmt" value="${order.purchAmt}"/></td></tr>
      <tr><td>Data:</td><td><input type="date" name="ordDate" value="${order.ordDate}"/></td></tr>
      <tr><td>Cliente:</td><td>
        <select name="customerId">
          <c:forEach var="c" items="${listCustomer}">
            <option value="${c.customerId}"
              <c:if test="${order != null && order.customerId == c.customerId}">selected</c:if>>
              ${c.custName}
            </option>
          </c:forEach>
        </select>
      </td></tr>
      <tr><td>Vendedor:</td><td>
        <select name="salesmanId">
          <c:forEach var="s" items="${listSalesman}">
            <option value="${s.salesmanId}"
              <c:if test="${order != null && order.salesmanId == s.salesmanId}">selected</c:if>>
              ${s.name}
            </option>
          </c:forEach>
        </select>
      </td></tr>
      <tr><td colspan="2"><input type="submit" value="Salvar"/></td></tr>
    </table>
  </form>
  <a href="order">Voltar</a>
</body>
</html>