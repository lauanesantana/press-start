<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link rel="stylesheet" href="/PressStart/home/css/style.css">
    </head>
    <body>
        
        <% if (request.getAttribute("msg") != null ) { %>
            <script>
                alert("<%= (String) request.getAttribute("msg") %>");
            </script>
        <% } %>
        <%
            String id = ""; 
            Cookie[] cookies = request.getCookies(); 
            if ( cookies != null ) { 
                for ( Cookie cookie : cookies ) { 
                    if (cookie.getName().equals("id") ) { 
                        id = cookie.getValue(); 
                        break; 
                    }
                }
            }
        %> 
        <h1> 𐙚 Login 𐙚 </h1>
          
         <form action="/PressStart/home?task=login" method="post">
            
            <label for="id">Id:</label>
            <input type="number" id="id" name="id" value="<%= id %>"required> <br/>
            <!-- <input text="text pattern="[0-9]*" id="id" name="id"   -->
            
            <label for="senha">Senha:</label>
            <input type="password" id="senha" name="senha" value="" required><br/>

            <input type="submit" value="Salvar">
            
        </form>
        
        <p>🍪 Este sistema usa cookies para lembrar o seu id na tela de login e para manter a sua sessão enquanto você está conectado.</p>
    </body>
</html>
