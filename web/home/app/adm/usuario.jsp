<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.Usuario" %>
<%@page import="model.UsuarioDAO" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Usuários</title>
    </head>
    <body>
        
        <% 
            ArrayList<Usuario> lista = new UsuarioDAO().getAll();
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Usuários</h1>
        
        <table>
            
            <tr>
                <th>Id</th>
                <th>Nome</th>
                <th>Tipo Usuário Id</th>
                <th>nascimento</th>
                <th>logradouro</th> 
                <th>numero</th> 
                <th>bairro</th>
                <th>cidade</th>
                <th>estado</th>
                <th>uf</th> 
                <th>cep</th>
                <th>ONG Id</th>
                <th></th>
                <th></th>
            </tr>
            
            <% for( Usuario us : lista ) { %>
                <tr>
                    
                    <td><%= us.getId() %></td>
                    <td><%= us.getNome() %></td>
                    <td><%= us.getTipoUsuarioId() %></td>
                    
                    <td><%= us.getNascimento() != null ? us.getNascimento() : "-" %></td>
                    <td><%= us.getLogradouro() != null ? us.getLogradouro() : "-" %></td>
                    
                    <td><%= us.getNumero() != null ? us.getNumero() : "-"%></td>
                    <td><%= us.getBairro() != null ? us.getBairro() : "-"%></td>
                    <td><%= us.getCidade() != null ? us.getCidade() : "-"%></td>
                    <td><%= us.getEstado() != null ? us.getEstado() : "-"%></td>
                    <td><%= us.getUf() != null ? us.getUf() : "-"%></td>
                    <td><%= us.getCep() != null ? us.getCep() : "-" %></td>
                    <td><%= us.getOngId() != null ? us.getOngId() : "-" %></td>
                    
                    
                    <td><a href="/PressStart/home/app/adm/usuario_form.jsp?id=<%= us.getId() %>">Alterar</a></td>
                    
                    <td><a href="/PressStart/home?task=usuario&action=delete&id=<%= us.getId()%>" onclick="return confirm('Deseja realmente excluir Usuário <%= us.getId() %> -- <%= us.getNome() %>')" >Excluir</a></td>
                    
                </tr>
            <% } %>
            
        </table>
            
        <button onclick="window.location.href='/PressStart/home/app/adm/usuario_form.jsp'">Adicionar</button>
        
    </body>
</html>
