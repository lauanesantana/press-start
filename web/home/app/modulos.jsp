<%@page pageEncoding="UTF-8"%>
<%@page import="model.Usuario"%>
<%@page import="model.TipoUsuario"%>

<%
    String nomeUsuarioSessao = ""; 
    if ( (session != null ) && ( session.getAttribute("usuario_sessao") != null ) ) { 
        Usuario usuarioSessao = (Usuario) session.getAttribute("usuario_sessao"); 
        
        nomeUsuarioSessao = usuarioSessao.getId() + " " + usuarioSessao.getNome(); 
        
    }
    TipoUsuario tipoUsuarioSessao = null; 
    if( ( session != null ) && (session.getAttribute("tipo_usuario_sessao") != null ) ) { 
        tipoUsuarioSessao = (TipoUsuario) session.getAttribute("tipo_usuario_sessao"); 
        
    }
%>

<link rel="stylesheet" href="/PressStart/home/css/style.css">

<h1> Menu </h1> 

<menu> 
    <li><a href="/PressStart/home/app/menu.jsp"> Home </a></li>
    
    <% if ( ( tipoUsuarioSessao != null ) && (tipoUsuarioSessao.getModuloAdministrativo().equals("S") == true )  ) { %> 
    <li><a href="/PressStart/home/app/adm/tipousuario.jsp"> Tipos Usuários </a></li>
    <li><a href="/PressStart/home/app/adm/usuario.jsp"> Usuários </a></li>
    <li><a href="/PressStart/home/app/adm/ong.jsp"> ONGs </a></li>
    <li><a href="/PressStart/home/app/adm/vaga.jsp"> Vagas </a></li>
    <% } %> 
    
    <!-- ponto que errei na primeira avaliação, rodei testes para garantir que aqui seja funcional e realmente delimite o acesso.. --> 
    <% if ( ( tipoUsuarioSessao != null ) && (tipoUsuarioSessao.getModuloOng().equals("S") == true )  ) { %> 
    <li><a href="/PressStart/home/app/ong/vaga.jsp"> Vagas </a></li>
    <% } %> 
    
    <li><a href="/PressStart/home?task=logout"><%=nomeUsuarioSessao %> -- Logout </a></li>
    
</menu>