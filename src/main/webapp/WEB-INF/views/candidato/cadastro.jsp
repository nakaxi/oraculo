<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cadastro</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            min-height: 100vh;
            background: #0d0d1a;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Georgia', serif;
            color: #f0e6d3;
            padding: 2rem;
        }
        .box {
            width: 100%;
            max-width: 520px;
            border: 1px solid #c9a84c44;
            padding: 2.5rem;
            background: #ffffff05;
        }
        h2 {
            color: #c9a84c;
            letter-spacing: 2px;
            margin-bottom: 0.5rem;
            font-size: 1.4rem;
        }
        .aviso {
            font-size: 0.8rem;
            opacity: 0.6;
            margin-bottom: 2rem;
            line-height: 1.5;
        }
        label {
            display: block;
            font-size: 0.8rem;
            letter-spacing: 1px;
            opacity: 0.7;
            margin-bottom: 0.3rem;
            margin-top: 1rem;
        }
        input, select {
            width: 100%;
            padding: 0.7rem;
            background: #ffffff0d;
            border: 1px solid #ffffff22;
            color: #f0e6d3;
            font-size: 1rem;
            outline: none;
        }
        input:focus, select:focus { border-color: #c9a84c; }
        select option { background: #1a1a2e; }
        button {
            width: 100%;
            margin-top: 2rem;
            padding: 0.9rem;
            background: transparent;
            border: 2px solid #c9a84c;
            color: #c9a84c;
            font-size: 1rem;
            letter-spacing: 2px;
            cursor: pointer;
            transition: all 0.3s;
        }
        button:hover { background: #c9a84c; color: #000; }
    </style>
</head>
<body>
    <div class="box">
        <h2>✦ CADASTRO</h2>
        <p class="aviso">
            Ao se cadastrar, você concorda em receber mensagens da Fatec ZL sobre o vestibular.
        </p>
        <form action="${pageContext.request.contextPath}/candidato/salvar" method="post">
            <label>NOME COMPLETO</label>
            <input type="text" name="nomeCompleto" required />

            <label>E-MAIL</label>
            <input type="email" name="email" required />

            <label>TELEFONE CELULAR</label>
            <input type="tel" name="telefoneCelular" required placeholder="(11) 99999-9999"/>

            <label>BAIRRO</label>
            <input type="text" name="bairro" required />

            <label>CURSO DE INTERESSE</label>
            <select name="cursoId" required>
                <option value="">Selecione...</option>
                <c:forEach var="curso" items="${cursos}">
                    <option value="${curso.id}">${curso.nome}</option>
                </c:forEach>
            </select>

            <button type="submit">ENVIAR</button>
        </form>
    </div>
</body>
</html>