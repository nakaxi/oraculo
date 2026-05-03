<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sua Mensagem</title>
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
            text-align: center;
            padding: 2rem;
        }
        .tipo {
            font-size: 0.9rem;
            letter-spacing: 3px;
            color: #c9a84c;
            margin-bottom: 2rem;
            text-transform: uppercase;
        }
        .mensagem {
            font-size: 1.6rem;
            line-height: 1.8;
            max-width: 700px;
            font-style: italic;
            margin-bottom: 3rem;
            text-shadow: 0 0 20px #c9a84c55;
        }
        .contador {
            font-size: 0.9rem;
            opacity: 0.5;
            margin-bottom: 1rem;
        }
        .barra {
            width: 300px;
            height: 4px;
            background: #ffffff22;
            border-radius: 2px;
            overflow: hidden;
        }
        .progresso {
            height: 100%;
            background: #c9a84c;
            animation: encher 15s linear forwards;
        }
        @keyframes encher {
            from { width: 0%; }
            to { width: 100%; }
        }
    </style>
    <script>
        let seg = 15;
        function contagem() {
            document.getElementById('seg').textContent = seg;
            if (seg <= 0) {
                window.location.href = '${pageContext.request.contextPath}/candidato/cadastro';
            }
            seg--;
            setTimeout(contagem, 1000);
        }
        window.onload = contagem;
    </script>
</head>
<body>
    <div class="tipo">✦ ${tipo} ✦</div>
    <div class="mensagem">"${mensagem}"</div>
    <div class="contador">Redirecionando em <span id="seg">15</span> segundos...</div>
    <div class="barra"><div class="progresso"></div></div>
</body>
</html>