<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Oráculo - Escolha</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            min-height: 100vh;
            background: #0d0d1a;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            font-family: 'Georgia', serif;
            color: #f0e6d3;
        }
        h2 {
            font-size: 2rem;
            margin-bottom: 0.5rem;
            color: #c9a84c;
            letter-spacing: 3px;
        }
        p { opacity: 0.7; margin-bottom: 3rem; }
        .cards {
            display: flex;
            gap: 2rem;
            flex-wrap: wrap;
            justify-content: center;
        }
        .card {
            width: 200px;
            padding: 2rem 1.5rem;
            border: 1px solid #c9a84c44;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s;
            text-decoration: none;
            color: #f0e6d3;
            background: #ffffff08;
        }
        .card:hover {
            background: #c9a84c22;
            border-color: #c9a84c;
            transform: translateY(-5px);
        }
        .card .icon { font-size: 2.5rem; margin-bottom: 1rem; }
        .card h3 { font-size: 1rem; letter-spacing: 1px; }
    </style>
</head>
<body>
    <h2>✦ O ORÁCULO FALA ✦</h2>
    <p>Escolha a área que deseja iluminar</p>
    <div class="cards">
        <a href="${pageContext.request.contextPath}/oraculo/mensagem/Vida Pessoal" class="card">
            <div class="icon">🌙</div>
            <h3>VIDA PESSOAL</h3>
        </a>
        <a href="${pageContext.request.contextPath}/oraculo/mensagem/Trabalho" class="card">
            <div class="icon">⚡</div>
            <h3>TRABALHO</h3>
        </a>
        <a href="${pageContext.request.contextPath}/oraculo/mensagem/Estudo" class="card">
            <div class="icon">📚</div>
            <h3>ESTUDO</h3>
        </a>
    </div>
</body>
</html>