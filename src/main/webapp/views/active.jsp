<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 28/01/2026
  Time: 21:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Activar solución</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body class="glass-bg">

<div class="glass-card">
    <h2>Activar solución legal</h2>

    <form action="${pageContext.request.contextPath}/procesar-activacion" method="post">
        <label>Tipo de solución:</label>
        <input type="text" name="tipo" placeholder="Ej: familia, propietarios, etc." required>

        <button class="glass-btn" type="submit">Activar</button>
    </form>

    <p class="mensaje">
        ${mensaje}
    </p>

    <button class="glass-btn-secondary"
            onclick="location.href='${pageContext.request.contextPath}/app'">
        Volver al inicio
    </button>
</div>

</body>
</html>