<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Painel - Candidatos</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 2rem; background: #f5f5f5; }
        h2 { margin-bottom: 1rem; }
        .filtros { display: flex; gap: 1rem; flex-wrap: wrap; margin-bottom: 1.5rem; }
        .filtros a { padding: 0.5rem 1rem; background: #2c3e50; color: #fff;
                     text-decoration: none; font-size: 0.85rem; }
        .filtros form { display: flex; gap: 0.5rem; }
        .filtros input, .filtros select {
            padding: 0.5rem; border: 1px solid #ccc; font-size: 0.85rem;
        }
        .filtros button { padding: 0.5rem 1rem; background: #2c3e50;
                          color: #fff; border: none; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 0.7rem; border: 1px solid #ddd; text-align: left; font-size: 0.85rem; }
        th { background: #333; color: #fff; }
    </style>
</head>
<body>
	<a href="${pageContext.request.contextPath}/admin/painel" 
   style="display:inline-block; margin-bottom:1rem; padding:0.6rem 1.2rem; background:#7f8c8d; color:#fff; text-decoration:none;">← Voltar</a>
    <h2>Painel de Candidatos</h2>

    <div class="filtros">
        <a href="${pageContext.request.contextPath}/consultaCandidatos/ordenadoPorCurso">Por Curso</a>
        <a href="${pageContext.request.contextPath}/consultaCandidatos/ordenadoPorBairro">Por Bairro</a>
        <a href="${pageContext.request.contextPath}/consultaCandidatos/primeiros10">10 Primeiros</a>
        <a href="${pageContext.request.contextPath}/consultaCandidatos/ultimos10">10 Últimos</a>

        <form action="${pageContext.request.contextPath}/consultaCandidatos/porBairro" method="get">
            <input type="text" name="bairro" placeholder="Bairro..." />
            <button type="submit">Filtrar</button>
        </form>

        <form action="${pageContext.request.contextPath}/consultaCandidatos/porCurso" method="get">
            <select name="id">
                <c:forEach var="curso" items="${cursos}">
                    <option value="${curso.id}">${curso.nome}</option>
                </c:forEach>
            </select>
            <button type="submit">Filtrar</button>
        </form>
    </div>

    <table>
        <tr>
            <th>Nome</th><th>Email</th><th>Telefone</th>
            <th>Bairro</th><th>Curso</th><th>Cadastro</th>
        </tr>
        <c:forEach var="c" items="${candidatos}">
            <tr>
                <td>${c.nomeCompleto}</td>
                <td>${c.email}</td>
                <td>${c.telefoneCelular}</td>
                <td>${c.bairro}</td>
                <td>${c.cursoInteresse.nome}</td>
                <td>${c.dataCadastro}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>