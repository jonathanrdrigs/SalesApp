<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Cliente</title></head>
<body>
  <h2><c:if test="${customer != null}">Editar</c:if><c:if test="${customer == null}">Novo</c:if> Cliente</h2>
  <form action="customer" method="post">
    <input type="hidden" name="action" value="<c:if test='${customer != null}'>update</c:if><c:if test='${customer == null}'>insert</c:if>"/>
    <c:if test="${customer != null}">
      <input type="hidden" name="id" value="${customer.customerId}"/>
    </c:if>
    <table>
      <tr><td>Nome:</td><td><input type="text" name="custName" value="${customer.custName}"/></td></tr>
      <tr><td>Cidade:</td><td><input type="text" name="city" value="${customer.city}"/></td></tr>
      <tr><td>Grade:</td><td><input type="number" name="grade" value="${customer.grade}"/></td></tr>
      <tr><td>Vendedor:</td><td>
        <select name="salesmanId">
          <c:forEach var="s" items="${listSalesman}">
            <option value="${s.salesmanId}"
              <c:if test="${customer != null && customer.salesmanId == s.salesmanId}">selected</c:if>>
              ${s.name}
            </option>
          </c:forEach>
        </select>
      </td></tr>
      <tr><td colspan="2"><input type="submit" value="Salvar"/></td></tr>
    </table>
  </form>
  <a href="customer">Voltar</a>
</body>
</html>