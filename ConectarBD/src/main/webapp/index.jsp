<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Teste de Conexão</title>
</head>
<body>
    <h2>Teste de Conexão com o Banco de Dados</h2>
    <form action="teste" method="get">
        <button type="submit">Testar Conexão</button>
    </form>
    <p><strong><%= request.getAttribute("mensagem") != null ? request.getAttribute("mensagem") : "" %></strong></p>
</body>
</html>
