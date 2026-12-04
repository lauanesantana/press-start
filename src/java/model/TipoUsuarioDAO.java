
package model;

import framework.config.AppConfig;
import framework.dao.DataAcessObject;
import framework.dao.DataBaseConnections;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class TipoUsuarioDAO extends DataAcessObject<TipoUsuario>{

    @Override
    public void insert(TipoUsuario t) throws Exception {
         Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        
        //alterei o nome da minha tabela
        String dml = "INSERT INTO tipo_usuario (id, modulo_administrativo, modulo_ong, modulo_voluntario) values (?, ?, ?, ?)"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
         
        preparedStatement.setInt (1, t.getId()); 
        preparedStatement.setString (2, t.getModuloAdministrativo()); 
        preparedStatement.setString (3, t.getModuloOng()); 
        preparedStatement.setString (4, t.getModuloVoluntario()); 
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        
        preparedStatement.execute(); 
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
    }

    @Override
    public void update(TipoUsuario t) throws Exception {
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        String dml = "UPDATE tipo_usuario SET modulo_administrativo = ?, modulo_ong = ?, modulo_voluntario = ? WHERE id = ?"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);

        preparedStatement.setInt (4, t.getId()); 
        preparedStatement.setString (1, t.getModuloAdministrativo()); 
        preparedStatement.setString (2, t.getModuloOng()); 
        preparedStatement.setString (3, t.getModuloVoluntario()); 
        
        
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        preparedStatement.execute();
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
    }

    @Override
    public void delete(TipoUsuario t) throws Exception {
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        String dml = "DELETE FROM tipo_usuario WHERE id = ?"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
         
        preparedStatement.setInt (1, t.getId()); 
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        preparedStatement.execute();
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
    }

    @Override
    public TipoUsuario getUnique(Object... values) throws Exception {
        
        TipoUsuario resultado = null; 
        
        String dql = "SELECT * FROM tipo_usuario WHERE id = ?"; 
        
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        PreparedStatement preparedStatement = connection.prepareStatement(dql);
        
        preparedStatement.setInt( 1, (int) values[0] );  
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
         
        ResultSet resultSet = preparedStatement.executeQuery(); 
        
        boolean status = resultSet.next(); 
        
        if ( status == true ) { 
            resultado = new TipoUsuario( (int) resultSet.getObject(1));
            
            //mesma ordem de criacao da tabela 
            resultado.setModuloAdministrativo((String) resultSet.getObject(2)); 
            resultado.setModuloOng((String) resultSet.getObject(3)); 
            resultado.setModuloVoluntario((String) resultSet.getObject(4)); 
        }
        
        resultSet.close();
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
        //vou passar minhas chaves primarias e ele tem que meretornar uma instancia, um ususario 
        
    }

    @Override
    public ArrayList<TipoUsuario> getAll() throws Exception {
        
        ArrayList<TipoUsuario> resultado = new ArrayList<>(); 
        
        String dql = "SELECT * FROM tipo_usuario"; 
        
        Connection connection = DataBaseConnections.getInstance().getConnection(); 
       
        Statement statement = connection.createStatement(); 
        
        ResultSet resultSet = statement.executeQuery(dql); 
        //ResultSetMetaData resultSetMetaData = resultSet.getMetaData(); 
        
        while ( resultSet.next() ) { 
            
            TipoUsuario tipoUsuario = new TipoUsuario ( (int) resultSet.getObject(1) ); 
            
            tipoUsuario.setModuloAdministrativo( (String) resultSet.getObject(2)); 
            tipoUsuario.setModuloOng( (String) resultSet.getObject(3)); 
            tipoUsuario.setModuloVoluntario( (String) resultSet.getObject(4)); 
        
            resultado.add(tipoUsuario); 
            //for (int i = 1; i <= resultSetMetaData.getColumnCount(); i++) { 
              //  Usuario usuario = new Usuario ( resultSet.getObject(1) ); 
            //}
        }
        resultSet.close();
        statement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
    }
       
}

