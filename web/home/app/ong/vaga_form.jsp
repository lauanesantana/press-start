<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Vaga" %>
<%@page import="model.VagaDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Vaga</title>
    </head>
    <body>
        
        <%
            String action = "new";
            Vaga vaga = null;
            String id = request.getParameter("id");
            if( id != null ) {
                vaga = new VagaDAO().getUnique( Integer.parseInt( id ) );
                
                if( vaga != null ) action = "update";
            }
        %>
        
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro Vaga</h1>
        
        <form action="/PressStart/home?task=vaga&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="text" pattern="[0-9]*" id="id" name="id" value="<%= vaga != null ? vaga.getId() : "" %>" required <%= vaga != null ? "readonly" : "" %>> <br/>
            
            <label for="ong_id">ONG Id:</label>
            <input type="text" pattern="[0-9]*" id="ong_id" name="ong_id" value="<%= vaga != null ? vaga.getOngId() : "" %>" required> <br/>
            
            <label for="titulo">Título:</label>
            <input type="text" id="titulo" name="titulo" value="<%= vaga != null ? vaga.getTitulo() : "" %>" required><br/>
            
            <label for="descricao">Descrição:</label>
            <input type="text" id="descricao" name="descricao" value="<%= ( vaga != null ) && ( vaga.getDescricao() != null ) ? vaga.getDescricao() : "" %>"><br/>
            
            <label for="data">Data:</label>
            <input type="date" id="data" name="data" value="<%= vaga != null ? vaga.getData() : "" %>" required><br/>
            
            <label for="quantidade">Quantidade:</label>
            <input type="text" pattern="[0-9]*" id="quantidade" name="quantidade" value="<%= vaga != null ? vaga.getQuantidade() : "" %>" required><br/>
            
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
