<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Painel - Mensagens</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 2rem; background: #f5f5f5; }
        h2 { margin-bottom: 1.5rem; }
        .form-box { background: #fff; padding: 1.5rem; margin-bottom: 2rem;
                    border: 1px solid #ddd; max-width: 500px; }
        label { display: block; margin-bottom: 0.3rem; font-size: 0.85rem; }
        select, textarea { width: 100%; padding: 0.6rem; border: 1px solid #ccc;
                           margin-bottom: 1rem; font-size: 1rem; }
        button { padding: 0.7rem 1.5rem; background: #2c3e50;
                 color: #fff; border: none; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 0.7rem; border: 1px solid #ddd; text-align: left; font-size: 0.9rem; }
        th { background: #333; color: #fff; }
        h3 { margin: 1.5rem 0 0.5rem; }
    </style>
</head>
<body>
	<a href="${pageContext.request.contextPath}/admin/painel" 
   style="display:inline-block; margin-bottom:1rem; padding:0.6rem 1.2rem; background:#7f8c8d; color:#fff; text-decoration:none;">← Voltar</a>
    
    <h2>Painel de Mensagens</h2>
    <div class="form-box">
        <form action="${pageContext.request.contextPath}/cadastraTipo/salvar" method="post">
            <label>Tipo</label>
            <select name="tipoDesc">
                <c:forEach var="tipo" items="${tipos}">
                    <option value="${tipo.descricao}">${tipo.descricao}</option>
                </c:forEach>
            </select>
            <label>Mensagem</label>
            <textarea name="texto" rows="3" required></textarea>
            <button type="submit">Cadastrar</button>
        </form>
    </div>

    <h3>Vida Pessoal</h3>
    <table>
        <tr><th>ID</th><th>Texto</th></tr>
        <c:forEach var="m" items="${vida}">
            <tr><td>${m.id}</td><td>${m.texto}</td></tr>
        </c:forEach>
    </table>

    <h3>Trabalho</h3>
    <table>
        <tr><th>ID</th><th>Texto</th></tr>
        <c:forEach var="m" items="${trabalho}">
            <tr><td>${m.id}</td><td>${m.texto}</td></tr>
        </c:forEach>
    </table>

    <h3>Estudo</h3>
    <table>
        <tr><th>ID</th><th>Texto</th></tr>
        <c:forEach var="m" items="${estudo}">
            <tr><td>${m.id}</td><td>${m.texto}</td></tr>
        </c:forEach>
    </table>
</body>
</html>