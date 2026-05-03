<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Painel</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; align-items: center;
               justify-content: center; min-height: 100vh; background: #1a1a2e; color: #fff; }
        .box { text-align: center; }
        h2 { margin-bottom: 2rem; letter-spacing: 2px; color: #c9a84c; }
        .opcoes { display: flex; flex-direction: column; gap: 1rem; }
        a.btn {
            padding: 1rem 2rem; background: transparent;
            border: 1px solid #c9a84c; color: #c9a84c;
            text-decoration: none; font-size: 1rem;
            letter-spacing: 1px; transition: all 0.3s;
        }
        a.btn:hover { background: #c9a84c; color: #000; }
    </style>
</head>
<body>
    <div class="box">
        <h2>✦ PAINEL ADMIN ✦</h2>
        <div class="opcoes">
            <a href="${pageContext.request.contextPath}/cadastraTipo/painel" class="btn">Mensagens</a>
            <a href="${pageContext.request.contextPath}/consultaCandidatos/painel" class="btn">Candidatos</a>
            <a href="${pageContext.request.contextPath}/curso" class="btn">Cursos</a>
        </div>
    </div>
</body>
</html>