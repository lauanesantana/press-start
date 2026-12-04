package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import framework.config.AppConfig; 
import framework.dao.DataAcessObject;
import framework.dao.DataBaseConnections;
import java.sql.Statement;
import java.sql.ResultSet; 

public class OngDAO extends DataAcessObject <Ong> {

    @Override
    public void insert(Ong t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "INSERT INTO ong (id, nome, cnpj, telefone, cidade) values (?, ?, ?, ?, ?)";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setInt( 1, t.getId() );
        preparedStatement.setString( 2, t.getNome() );
        preparedStatement.setString( 3, t.getCnpj() );
        preparedStatement.setString( 4, t.getTelefone() );
        preparedStatement.setString( 5, t.getCidade() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void update(Ong t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "UPDATE ong SET nome = ?, cnpj = ?, telefone = ?, cidade = ? WHERE id = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setString( 1, t.getNome() );
        preparedStatement.setString( 2, t.getCnpj() );
        preparedStatement.setString( 3, t.getTelefone() );
        preparedStatement.setString( 4, t.getCidade() );
        preparedStatement.setInt( 5, t.getId() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void delete(Ong t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "DELETE FROM ong WHERE id = ?";
        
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
    public Ong getUnique(Object... values) throws Exception {
        
        Ong resultado = null;
        
        String dql = "SELECT * FROM ong WHERE id = ?";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        PreparedStatement preparedStatement = connection.prepareStatement(dql);
        
        preparedStatement.setInt( 1,  (int) values[0] );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        ResultSet resultSet = preparedStatement.executeQuery();
        
        boolean status = resultSet.next();
        
        if( status == true ) {
            
            resultado = new Ong( (int) resultSet.getObject(1) );
            resultado.setNome( (String) resultSet.getObject(2) );
            resultado.setCnpj( (String) resultSet.getObject(3) );
            resultado.setTelefone( (String) resultSet.getObject(4) );
            resultado.setCidade( (String) resultSet.getObject(5) );
            
        }
        
        resultSet.close();
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

    @Override
    public ArrayList<Ong> getAll() throws Exception {
        
        ArrayList<Ong> resultado = new ArrayList<>();
        
        String dql = "SELECT * FROM ong";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(dql);
        
        while( resultSet.next() ) {
            
            Ong ong = new Ong( (int) resultSet.getObject(1) );
            ong.setNome( (String) resultSet.getObject(2) );
            ong.setCnpj( (String) resultSet.getObject(3) );
            ong.setTelefone( (String) resultSet.getObject(4) );
            ong.setCidade( (String) resultSet.getObject(5) );
            
            resultado.add(ong);
            
        }
        
        resultSet.close();
        statement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

}
