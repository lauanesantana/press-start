package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; 

import framework.log.ExceptionLogTrack;
import jakarta.servlet.http.Cookie;

import model.*;

public class FrontController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String task = req.getParameter("task");
        
        try {
        
            switch (task) {
                
                case "login": doDefault(req, resp); break;
  
                case "logout": doGetLogout(req, resp); break;

                case "tipousuario": doGetTipoUsuario(req, resp); break;
                
                case "usuario": doGetUsuario(req, resp); break;
                
                case "ong": doGetOng(req, resp); break;
                
                case "vaga": doGetVaga(req, resp); break;

                case null:
                default:
                    doDefault(req, resp);

            }
            
        } catch(Exception ex) {
            ExceptionLogTrack.getInstance().addLog(ex);
            throw new ServletException( ex );
        }
        
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String task = req.getParameter("task");
        
        try {
        
            switch (task) {
                
                case "login": doPostLogin(req, resp); break;
                
                case "tipousuario": doPostTipoUsuario(req, resp); break;
                
                case "usuario": doPostUsuario(req, resp); break;
                
                case "ong": doPostOng(req, resp); break;
                
                case "vaga": doPostVaga(req, resp); break;

                case null:
                default:
                    doDefault(req, resp);

            }
            
        } catch(Exception ex) {
            ExceptionLogTrack.getInstance().addLog(ex);
            throw new ServletException( ex );
        }
        
    }


    
    
    private void doDefault(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        req.getRequestDispatcher("/home/login.jsp").forward(req, resp);
        
    }
    
    private void doGetLogout(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        HttpSession sessao = req.getSession(false); 
        if ( sessao != null ) { 
            
            sessao.removeAttribute("tipo_usuario_sessao"); 
            sessao.removeAttribute("usuario_sessao");
            sessao.invalidate();
            
            
            
        }
        req.getRequestDispatcher("/home/login.jsp").forward(req, resp);
    
    }
    
    private void doGetTipoUsuario(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action");
        
        if( ( action != null ) && ( action.equals("delete") ) ) {
            
            int id = Integer.parseInt( req.getParameter("id") );
            
            TipoUsuario usTp = new TipoUsuario(id); // bean
            
            TipoUsuarioDAO dao = new TipoUsuarioDAO(); // dao
            
            dao.delete(usTp);
            
        }
        
        req.getRequestDispatcher("/home/app/adm/tipousuario.jsp").forward(req, resp);
        
        
    }
    
    private void doGetUsuario(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action");
        
        if( ( action != null ) && ( action.equals("delete") ) ) {
            
            int id = Integer.parseInt( req.getParameter("id") );
            
            Usuario us = new Usuario(id); // bean
            
            UsuarioDAO dao = new UsuarioDAO(); // dao
            
            dao.delete(us);
            
        }
        
        req.getRequestDispatcher("/home/app/adm/usuario.jsp").forward(req, resp);
        
        
    }
    
    private void doPostLogin(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        int id = Integer.parseInt( req.getParameter("id") );
        String senha = req.getParameter("senha");
        
        UsuarioDAO dao = new UsuarioDAO(); //dao; 
        
        Usuario us = dao.getUnique(id); 
        
        Usuario usTry = new Usuario(id); 
        usTry.setSenha(senha); 
        
        Cookie cookieId = new Cookie("id", String.valueOf(id) ); 
        cookieId.setMaxAge(60 * 2 ); //segundos 
        resp.addCookie(cookieId);
        
        
        if ( ( us != null ) && ( us.getSenha().equals( usTry.getSenha() ) ) ) { 
            //logar 
            
            TipoUsuario usTp = new TipoUsuarioDAO().getUnique( us.getTipoUsuarioId() ); 
            
            //isso da do lado do servidor
            // a partir da sua requisicao, ele nao deixa vc logar de novo 
            // tenta pegar uma sessao existente 
            // to tentando logar, por medida de seguranca se eja existir uma sessao, se isso me retornar diferente d enulo, vc ja envalida a sessao
            
            HttpSession sessao = req.getSession(false); 
            if ( sessao != null ) { 
                sessao.invalidate();
            }
            //qualquer requisicao que meu usuario fazer, qnd bater no servidor, eu chamo meu obj de sessao e pego meus dois objetos salvos e adiconados ça do do comeco 
            sessao = req.getSession(true); 
            
            //quanto tempo meu servidor dura 
            
            sessao.setMaxInactiveInterval( 60 * 10 ); // segundos 
            sessao.setAttribute("tipo_usuario_sessao", usTp);
            sessao.setAttribute("usuario_sessao", us);
            
            //aqui eu crio a figura do meu menu
            //internamente no meu servidor, eu redicreciono ele para outro lugar
            req.getRequestDispatcher("/home/app/menu.jsp").forward(req, resp);
            
        } else {
            req.setAttribute("msg", "id e/ou senha incorreta ☹☹☹☹☹");
            req.getRequestDispatcher("/home/login.jsp").forward(req, resp);
        
        }
    }
    
    private void doPostTipoUsuario(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action"); // new || update
        
        int id = Integer.parseInt( req.getParameter("id") );
        
        String moduloAdministrativo = req.getParameter("modulo_administrativo");
        if( moduloAdministrativo == null ) moduloAdministrativo = "N";
        
        String moduloOng = req.getParameter("modulo_ong");
        if( moduloOng == null ) moduloOng = "N";
        
        String moduloVoluntario = req.getParameter("modulo_voluntario");
        if( moduloVoluntario == null ) moduloVoluntario = "N";
        
        TipoUsuario usTp = new TipoUsuario(id); // bean
        usTp.setModuloAdministrativo(moduloAdministrativo);
        usTp.setModuloVoluntario(moduloVoluntario);
        usTp.setModuloOng(moduloOng);
        
        TipoUsuarioDAO dao = new TipoUsuarioDAO(); // dao
        
        if( action.equals("new") ) dao.insert( usTp );
        
        if( action.equals("update") ) dao.update( usTp );
        
        req.getRequestDispatcher("/home/app/adm/tipousuario.jsp").forward(req, resp);
        
    }
    
    private void doPostUsuario(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action"); // new || update
        
        int id = Integer.parseInt( req.getParameter("id") );
        String nome = req.getParameter("nome");
        String senha = req.getParameter("senha");
        int tipoUsuarioId = Integer.parseInt( req.getParameter("tipo_usuario_id") );
        
        Usuario us = new Usuario(id); // bean
        us.setNome(nome);
        
        if( senha.length() > 20 ) {
            us.setSenhaHash(senha);
        } else {
            us.setSenha(senha);
        }
        
        us.setTipoUsuarioId(tipoUsuarioId);
        
        String nascimento = req.getParameter("nascimento"); 
        if ( nascimento.isBlank() ) { 
            nascimento = null; 
        }
        
        String logradouro = req.getParameter("logradouro"); 
        if ( logradouro.isBlank() ) { 
            logradouro = null; 
        }
        
        String numero = req.getParameter("numero"); 
        if ( numero.isBlank() ) { 
            numero = null; 
        }
        
        String bairro = req.getParameter("bairro"); 
        if ( bairro.isBlank() ) { 
            bairro = null; 
        }
        
        String cidade = req.getParameter("cidade"); 
        if ( cidade.isBlank() ) { 
            cidade = null; 
        }
        
        String estado = req.getParameter("estado"); 
        if ( estado.isBlank() ) { 
            estado = null; 
        }
        String uf = req.getParameter("uf"); 
        if ( uf.isBlank() ) { 
            uf = null; 
        }
        
        String cep = req.getParameter("cep"); 
        if ( cep.isBlank() ) { 
            cep = null; 
        }
        
        us.setNascimento(nascimento);
        us.setLogradouro(logradouro);
        us.setNumero(numero);
        us.setBairro(bairro);
        us.setCidade(cidade);
        us.setEstado(estado);
        us.setUf(uf);
        us.setCep(cep);
        
        // FK opcional: campo vazio vira null (por isso Integer)
        String ongId = req.getParameter("ong_id");
        if ( ( ongId == null ) || ongId.isBlank() ) {
            us.setOngId(null);
        } else {
            us.setOngId( Integer.parseInt( ongId ) );
        }
        
        UsuarioDAO dao = new UsuarioDAO(); // dao
        
        if( action.equals("new") ) dao.insert( us );
        
        if( action.equals("update") ) dao.update( us );
        
        req.getRequestDispatcher("/home/app/adm/usuario.jsp").forward(req, resp);
        
    }
    
    private void doGetOng(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action");
        
        if( ( action != null ) && ( action.equals("delete") ) ) {
            
            int id = Integer.parseInt( req.getParameter("id") );
            
            Ong ong = new Ong(id); // bean
            
            OngDAO dao = new OngDAO(); // dao
            
            dao.delete(ong);
            
        }
        
        req.getRequestDispatcher("/home/app/adm/ong.jsp").forward(req, resp);
        
    }
    
    private void doPostOng(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action"); // new || update
        
        int id = Integer.parseInt( req.getParameter("id") );
        String nome = req.getParameter("nome");
        
        Ong ong = new Ong(id); // bean
        ong.setNome(nome);
        
        String cnpj = req.getParameter("cnpj"); 
        if ( cnpj.isBlank() ) { 
            cnpj = null; 
        }
        
        String telefone = req.getParameter("telefone"); 
        if ( telefone.isBlank() ) { 
            telefone = null; 
        }
        
        String cidade = req.getParameter("cidade"); 
        if ( cidade.isBlank() ) { 
            cidade = null; 
        }
        
        ong.setCnpj(cnpj);
        ong.setTelefone(telefone);
        ong.setCidade(cidade);
        
        OngDAO dao = new OngDAO(); // dao
        
        if( action.equals("new") ) dao.insert( ong );
        
        if( action.equals("update") ) dao.update( ong );
        
        req.getRequestDispatcher("/home/app/adm/ong.jsp").forward(req, resp);
        
    }
    
    private void doGetVaga(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action");
        
        if( ( action != null ) && ( action.equals("delete") ) ) {
            
            int id = Integer.parseInt( req.getParameter("id") );
            
            Vaga vaga = new Vaga(id); // bean
            
            VagaDAO dao = new VagaDAO(); // dao
            
            dao.delete(vaga);
            
        }
        
        req.getRequestDispatcher( paginaVaga(req) ).forward(req, resp);
        
    }
    
    private void doPostVaga(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        
        String action = req.getParameter("action"); // new || update
        
        int id = Integer.parseInt( req.getParameter("id") );
        int ongId = Integer.parseInt( req.getParameter("ong_id") );
        String titulo = req.getParameter("titulo");
        String data = req.getParameter("data");
        int quantidade = Integer.parseInt( req.getParameter("quantidade") );
        
        String descricao = req.getParameter("descricao"); 
        if ( descricao.isBlank() ) { 
            descricao = null; 
        }
        
        Vaga vaga = new Vaga(id); // bean
        vaga.setOngId(ongId);
        vaga.setTitulo(titulo);
        vaga.setDescricao(descricao);
        vaga.setData(data);
        vaga.setQuantidade(quantidade);
        
        VagaDAO dao = new VagaDAO(); // dao
        
        if( action.equals("new") ) dao.insert( vaga );
        
        if( action.equals("update") ) dao.update( vaga );
        
        req.getRequestDispatcher( paginaVaga(req) ).forward(req, resp);
        
    }

    // admin volta para a tela de vagas do adm; ONG volta para a tela de vagas da ong
    private String paginaVaga(HttpServletRequest req) {
        
        TipoUsuario tp = (TipoUsuario) req.getSession(false).getAttribute("tipo_usuario_sessao");
        
        if ( tp.getModuloAdministrativo().equals("S") ) {
            return "/home/app/adm/vaga.jsp";
        }
        return "/home/app/ong/vaga.jsp";
        
    }
}
