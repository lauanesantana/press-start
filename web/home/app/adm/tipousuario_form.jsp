<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.TipoUsuario" %>
<%@page import="model.TipoUsuarioDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Tipo Usuário</title>
    </head>
    <body>
        
        <%
            String action = "new";
            TipoUsuario tpUs = null;
            String id = request.getParameter("id");
            if( id != null ) {
                tpUs = new TipoUsuarioDAO().getUnique( Integer.parseInt( id ) );
                
                if( tpUs != null ) action = "update";
            }
        %>
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro Tipo Usuário</h1>
        
        <form action="/PressStart/home?task=tipousuario&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="number" id="id" name="id" value="<%= tpUs != null ? tpUs.getId() : "" %>" required <%= tpUs != null ? "readonly" : "" %>> <br/>
            
            <input type="checkbox" id="modulo_administrativo" name="modulo_administrativo" value="S" <%= ( (tpUs != null) && ( tpUs.getModuloAdministrativo().equals("S") ) ) ? "checked" : "" %> >
            <label for="modulo_administrativo">Módulo Administrativo</label> <br> <br>
            
            <input type="checkbox" id="modulo_ong" name="modulo_ong" value="S" <%= ( (tpUs != null) && ( tpUs.getModuloOng().equals("S") ) ) ? "checked" : "" %> >
            <label for="modulo_ong">Módulo ONG</label> <br> <br>
            
            <input type="checkbox" id="modulo_voluntario" name="modulo_voluntario" value="S" <%= ( (tpUs != null) && ( tpUs.getModuloVoluntario().equals("S") ) ) ? "checked" : "" %> >
            <label for="modulo_voluntario">Módulo Voluntário</label> <br> <br>
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
