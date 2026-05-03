<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Login</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; align-items: center;
               justify-content: center; min-height: 100vh; background: #1a1a2e; }
        .box { background: #fff; padding: 2rem; width: 320px; }
        h2 { margin-bottom: 1.5rem; font-size: 1.2rem; }
        label { display: block; margin-bottom: 0.3rem; font-size: 0.85rem; }
        input { width: 100%; padding: 0.6rem; border: 1px solid #ccc;
                margin-bottom: 1rem; font-size: 1rem; }
        button { width: 100%; padding: 0.7rem; background: #2c3e50;
                 color: #fff; border: none; cursor: pointer; }
        .erro { color: red; font-size: 0.85rem; margin-bottom: 1rem; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Acesso Restrito</h2>
        <c:if test="${not empty erro}">
            <div class="erro">${erro}</div>
        </c:if>
        <form action="${pageContext.request.contextPath}/admin/login" method="post">
            <label>Login</label>
            <input type="text" name="login" required />
            <label>Senha</label>
            <input type="password" name="senha" required />
            <button type="submit">Entrar</button>
        </form>
    </div>
</body>
</html>