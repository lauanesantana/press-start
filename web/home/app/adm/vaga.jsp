<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.Vaga" %>
<%@page import="model.VagaDAO" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Vagas</title>
    </head>
    <body>
        
        <% 
            ArrayList<Vaga> lista = new VagaDAO().getAll();
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Vagas</h1>
        
        <table>
            
            <tr>
                <th>Id</th>
                <th>ONG Id</th>
                <th>Título</th>
                <th>Descrição</th>
                <th>Data</th>
                <th>Quantidade</th>
                <th></th>
                <th></th>
            </tr>
            
            <% for( Vaga vaga : lista ) { %>
                <tr>
                    
                    <td><%= vaga.getId() %></td>
                    <td><%= vaga.getOngId() %></td>
                    <td><%= vaga.getTitulo() %></td>
                    <td><%= vaga.getDescricao() != null ? vaga.getDescricao() : "-" %></td>
                    <td><%= vaga.getData() %></td>
                    <td><%= vaga.getQuantidade() %></td>
                    
                    <td><a href="/PressStart/home/app/adm/vaga_form.jsp?id=<%= vaga.getId() %>">Alterar</a></td>
                    
                    <td><a href="/PressStart/home?task=vaga&action=delete&id=<%= vaga.getId()%>" onclick="return confirm('Deseja realmente excluir Vaga <%= vaga.getId() %> -- <%= vaga.getTitulo() %>')" >Excluir</a></td>
                    
                </tr>
            <% } %>
            
        </table>
            
        <button onclick="window.location.href='/PressStart/home/app/adm/vaga_form.jsp'">Adicionar</button>
        
    </body>
</html>
