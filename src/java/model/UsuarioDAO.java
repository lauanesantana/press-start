package model;

import model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import framework.config.AppConfig; 
import framework.dao.DataAcessObject;
import framework.dao.DataBaseConnections;
import java.sql.Statement;
import java.sql.ResultSet; 
import java.sql.Types;

public class UsuarioDAO extends DataAcessObject <Usuario> {

    @Override
    public void insert(Usuario t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "INSERT INTO usuario (id, nome, senha, tipo_usuario_id, nascimento, logradouro, numero, bairro, cidade, estado, uf, cep, ong_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setInt( 1, t.getId() );
        preparedStatement.setString( 2, t.getNome() );
        preparedStatement.setString( 3, t.getSenha() );
        preparedStatement.setInt( 4, t.getTipoUsuarioId() );
        
        preparedStatement.setString( 5, t.getNascimento() );
        preparedStatement.setString( 6, t.getLogradouro() );
        preparedStatement.setString( 7, t.getNumero() );
        preparedStatement.setString( 8, t.getBairro() );
        preparedStatement.setString( 9, t.getCidade() );
        preparedStatement.setString( 10, t.getEstado() );
        preparedStatement.setString( 11, t.getUf() );
        preparedStatement.setString( 12, t.getCep() );
        
        // FK opcional: Integer pode ser null
        if( t.getOngId() != null ) {
            preparedStatement.setInt( 13, t.getOngId() );
        } else {
            preparedStatement.setNull( 13, Types.INTEGER );
        }
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void update(Usuario t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "UPDATE usuario SET nome = ?, senha = ?, tipo_usuario_id = ?, nascimento = ?, logradouro = ?, numero = ?, bairro = ?, cidade = ?, "
                + "estado = ?, uf = ?, cep = ?, ong_id = ? WHERE id = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setString( 1, t.getNome() );
        preparedStatement.setString( 2, t.getSenha() );
        preparedStatement.setInt(3, t.getTipoUsuarioId() );
        
        preparedStatement.setString( 4, t.getNascimento() );
        preparedStatement.setString( 5, t.getLogradouro() );
        preparedStatement.setString( 6, t.getNumero() );
        preparedStatement.setString( 7, t.getBairro() );
        preparedStatement.setString( 8, t.getCidade() );
        preparedStatement.setString( 9, t.getEstado() );
        preparedStatement.setString( 10, t.getUf() );
        preparedStatement.setString( 11, t.getCep() );
        
        if( t.getOngId() != null ) {
            preparedStatement.setInt( 12, t.getOngId() );
        } else {
            preparedStatement.setNull( 12, Types.INTEGER );
        }
        
        preparedStatement.setInt( 13, t.getId() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void delete(Usuario t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "DELETE FROM usuario WHERE id = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setInt( 1, t.getId() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public Usuario getUnique(Object... values) throws Exception {
        
        Usuario resultado = null;
        
        String dql = "SELECT * FROM usuario WHERE id = ?";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        PreparedStatement preparedStatement = connection.prepareStatement(dql);
        
        preparedStatement.setInt( 1,  (int) values[0] );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        ResultSet resultSet = preparedStatement.executeQuery();
        
        boolean status = resultSet.next();
        
        if( status == true ) {
            
            resultado = new Usuario( (int) resultSet.getObject(1) );
            
            //se eu nao preencho o text field, ele vem no formulario como vazio (nao vem como nulo)
            // porem o nascimento nao: ele pode vir como nulo, e dessa forma eu nao consigo tratar. 
            resultado.setNome( (String) resultSet.getObject(2) );
            resultado.setSenhaHash( (String) resultSet.getObject(3) );
            resultado.setTipoUsuarioId( (int) resultSet.getObject(4) );
            
            //aqui trato meu campo por ser date 
            if  ( resultSet.getObject(5) != null ) { 
                resultado.setNascimento( resultSet.getObject(5).toString());
                //nascimento date na tabela (tratar da mesma forma para outros campos não varchar, como 'hour' 
            }
            //mesma ordem da tabela: 6 logradouro, 7 numero, 8 bairro, 9 cidade, 10 estado, 11 uf, 12 cep, 13 ong_id
            resultado.setLogradouro( (String) resultSet.getObject(6) );
            resultado.setNumero( (String) resultSet.getObject(7) );
            resultado.setBairro( (String) resultSet.getObject(8) );
            resultado.setCidade( (String) resultSet.getObject(9) );
            resultado.setEstado( (String) resultSet.getObject(10) );
            resultado.setUf( (String) resultSet.getObject(11) );
            resultado.setCep( (String) resultSet.getObject(12) );
            resultado.setOngId( (Integer) resultSet.getObject(13) );
            
            
        }
        
        resultSet.close();
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

    @Override
    public ArrayList<Usuario> getAll() throws Exception {
        
        ArrayList<Usuario> resultado = new ArrayList<>();
        
        String dql = "SELECT * FROM usuario";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(dql);
        
        while( resultSet.next() ) {
            
            Usuario usuario = new Usuario( (int) resultSet.getObject( 1 ) );
            usuario.setNome( (String) resultSet.getObject( 2 ) );
            usuario.setSenhaHash( (String) resultSet.getObject( 3 ) );
            usuario.setTipoUsuarioId( (int) resultSet.getObject(4) );
            
            if  ( resultSet.getObject(5) != null ) { 
                usuario.setNascimento( resultSet.getObject(5).toString());
                //nascimento date na tabela (tratar da mesma forma para outros campos não varchar, como 'hour' 
            }
            //mesma ordem da tabela: 6 logradouro, 7 numero, 8 bairro, 9 cidade, 10 estado, 11 uf, 12 cep, 13 ong_id
            usuario.setLogradouro( (String) resultSet.getObject(6) );
            usuario.setNumero( (String) resultSet.getObject(7) );
            usuario.setBairro( (String) resultSet.getObject(8) );
            usuario.setCidade( (String) resultSet.getObject(9) );
            usuario.setEstado( (String) resultSet.getObject(10) );
            usuario.setUf( (String) resultSet.getObject(11) );
            usuario.setCep( (String) resultSet.getObject(12) );
            usuario.setOngId( (Integer) resultSet.getObject(13) );
            
            
            
            resultado.add(usuario);
            
        }
        
        resultSet.close();
        statement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

}
