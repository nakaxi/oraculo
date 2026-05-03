<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Curso</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 2rem; background: #f5f5f5; }
        .box { max-width: 480px; background: #fff; padding: 2rem; border: 1px solid #ddd; }
        h2 { margin-bottom: 1.5rem; }
        label { display: block; margin-bottom: 0.3rem; font-size: 0.9rem; }
        input {
            width: 100%; padding: 0.6rem;
            border: 1px solid #ccc; margin-bottom: 1rem; font-size: 1rem;
        }
        button {
            padding: 0.7rem 1.5rem; background: #2c3e50;
            color: #fff; border: none; cursor: pointer; font-size: 1rem;
        }
        a { margin-left: 1rem; color: #666; text-decoration: none; }
    </style>
</head>
<body>
    <div class="box">
        <h2>${empty curso.id ? 'Novo Curso' : 'Editar Curso'}</h2>
        <form action="${pageContext.request.contextPath}/curso/salvar" method="post">
            <input type="hidden" name="id" value="${curso.id}" />
            <label>Nome</label>
            <input type="text" name="nome" value="${curso.nome}" required />
            <label>Descrição</label>
            <input type="text" name="descricao" value="${curso.descricao}" />
            <button type="submit">Salvar</button>
            <a href="${pageContext.request.contextPath}/curso">Cancelar</a>
        </form>
    </div>
</body>
</html>