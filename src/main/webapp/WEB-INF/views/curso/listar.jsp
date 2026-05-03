<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cursos</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 2rem; background: #f5f5f5; }
        h2 { margin-bottom: 1rem; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 0.8rem; border: 1px solid #ddd; text-align: left; }
        th { background: #333; color: #fff; }
        a.btn { padding: 0.4rem 0.8rem; background: #333; color: #fff;
                text-decoration: none; font-size: 0.85rem; }
        a.btn.danger { background: #c0392b; }
        a.novo { display: inline-block; margin-bottom: 1rem; padding: 0.6rem 1.2rem;
                 background: #2c3e50; color: #fff; text-decoration: none; }
        a.voltar { display: inline-block; margin-bottom: 1rem; margin-right: 1rem;
                   padding: 0.6rem 1.2rem; background: #7f8c8d; color: #fff; text-decoration: none; }
    </style>
</head>
<body>
    <h2>Cursos Fatec ZL</h2>
    <a href="${pageContext.request.contextPath}/admin/painel" class="voltar">← Voltar</a>
    <a href="${pageContext.request.contextPath}/curso/novo" class="novo">+ Novo Curso</a>
    <table>
        <tr><th>ID</th><th>Nome</th><th>Descrição</th><th>Ações</th></tr>
        <c:forEach var="curso" items="${cursos}">
            <tr>
                <td>${curso.id}</td>
                <td>${curso.nome}</td>
                <td>${curso.descricao}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/curso/editar/${curso.id}" class="btn">Editar</a>
                    <a href="${pageContext.request.contextPath}/curso/excluir/${curso.id}" class="btn danger"
                       onclick="return confirm('Excluir?')">Excluir</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>