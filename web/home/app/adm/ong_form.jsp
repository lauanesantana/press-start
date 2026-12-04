<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Ong" %>
<%@page import="model.OngDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro ONG</title>
    </head>
    <body>
        
        <%
            String action = "new";
            Ong ong = null;
            String id = request.getParameter("id");
            if( id != null ) {
                ong = new OngDAO().getUnique( Integer.parseInt( id ) );
                
                if( ong != null ) action = "update";
            }
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro ONG</h1>
        
        <form action="/PressStart/home?task=ong&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="text" pattern="[0-9]*" id="id" name="id" value="<%= ong != null ? ong.getId() : "" %>" required <%= ong != null ? "readonly" : "" %>> <br/>
            
            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" value="<%= ong != null ? ong.getNome() : "" %>" required><br/>
            
            <label for="cnpj">CNPJ:</label>
            <input type="text" pattern="[0-9]{2}\.[0-9]{3}\.[0-9]{3}/[0-9]{4}-[0-9]{2}" title="Ex.: 12.345.678/0001-90" id="cnpj" name="cnpj" value="<%= ( ong != null ) && ( ong.getCnpj() != null ) ? ong.getCnpj() : "" %>"><br/>
            
            <label for="telefone">Telefone:</label>
            <input type="text" pattern="\([0-9]{2}\) [0-9]{4,5}-[0-9]{4}" title="Ex.: (16) 3333-1111" id="telefone" name="telefone" value="<%= ( ong != null ) && ( ong.getTelefone() != null ) ? ong.getTelefone() : "" %>"><br/>
            
            <label for="cidade">Cidade:</label>
            <input type="text" id="cidade" name="cidade" value="<%= ( ong != null ) && ( ong.getCidade() != null ) ? ong.getCidade() : "" %>"><br/>
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
