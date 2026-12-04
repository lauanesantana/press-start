<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.Ong" %>
<%@page import="model.OngDAO" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>ONGs</title>
    </head>
    <body>
        
        <% 
            ArrayList<Ong> lista = new OngDAO().getAll();
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>ONGs</h1>
        
        <table>
            
            <tr>
                <th>Id</th>
                <th>Nome</th>
                <th>CNPJ</th>
                <th>Telefone</th>
                <th>Cidade</th>
                <th></th>
                <th></th>
            </tr>
            
            <% for( Ong ong : lista ) { %>
                <tr>
                    
                    <td><%= ong.getId() %></td>
                    <td><%= ong.getNome() %></td>
                    <td><%= ong.getCnpj() != null ? ong.getCnpj() : "-" %></td>
                    <td><%= ong.getTelefone() != null ? ong.getTelefone() : "-" %></td>
                    <td><%= ong.getCidade() != null ? ong.getCidade() : "-" %></td>
                    
                    <td><a href="/PressStart/home/app/adm/ong_form.jsp?id=<%= ong.getId() %>">Alterar</a></td>
                    
                    <td><a href="/PressStart/home?task=ong&action=delete&id=<%= ong.getId()%>" onclick="return confirm('Deseja realmente excluir ONG <%= ong.getId() %> -- <%= ong.getNome() %>')" >Excluir</a></td>
                    
                </tr>
            <% } %>
            
        </table>
            
        <button onclick="window.location.href='/PressStart/home/app/adm/ong_form.jsp'">Adicionar</button>
        
    </body>
</html>
