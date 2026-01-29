<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 29/01/2026
  Time: 2:34
  To change this template use File | Settings | File Templates.
--%>

<!-- Codigo solo para mostrar una conexion con servlet -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<body>
<h2>Insertar dato</h2>
<form action="${pageContext.request.contextPath}/data" method="post">
  <input type="text" name="dato" placeholder="Escribe algo" required />
  <button type="submit">Enviar (POST)</button>
</form>

<h2>Ver datos</h2>
<form action="${pageContext.request.contextPath}/data" method="get">
  <button type="submit">Obtener datos (GET)</button>
</form>
</body>

