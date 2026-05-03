<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Oráculo Fatec ZL</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            height: 100vh;
            background: url('/images/oraculo-bg.jpg') no-repeat center center fixed;
            background-size: cover;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            font-family: 'Georgia', serif;
            color: #f0e6d3;
        }
        .overlay {
            position: fixed;
            inset: 0;
            background: rgba(0,0,0,0.6);
        }
        .content {
            position: relative;
            z-index: 1;
            text-align: center;
        }
        h1 {
            font-size: 3.5rem;
            text-shadow: 0 0 30px #c9a84c;
            margin-bottom: 1rem;
            letter-spacing: 4px;
        }
        p {
            font-size: 1.2rem;
            margin-bottom: 2.5rem;
            opacity: 0.85;
        }
        a.btn {
            padding: 1rem 2.5rem;
            background: transparent;
            border: 2px solid #c9a84c;
            color: #c9a84c;
            font-size: 1.1rem;
            text-decoration: none;
            letter-spacing: 2px;
            transition: all 0.3s;
        }
        a.btn:hover {
            background: #c9a84c;
            color: #000;
        }
    </style>
</head>
<body>
    <div class="overlay"></div>
    <div class="content">
        <h1>✦ ORÁCULO ✦</h1>
        <p>Descubra o que o universo reserva para você</p>
        <a href="${pageContext.request.contextPath}/oraculo" class="btn">CONSULTAR O ORÁCULO</a>
        </div>
</body>
</html>
