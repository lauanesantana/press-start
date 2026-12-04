package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import framework.config.AppConfig; 
import framework.dao.DataAcessObject;
import framework.dao.DataBaseConnections;
import java.sql.Statement;
import java.sql.ResultSet; 

public class VagaDAO extends DataAcessObject <Vaga> {

    @Override
    public void insert(Vaga t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "INSERT INTO vaga (id, ong_id, titulo, descricao, data, quantidade) values (?, ?, ?, ?, ?, ?)";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setInt( 1, t.getId() );
        preparedStatement.setInt( 2, t.getOngId() );
        preparedStatement.setString( 3, t.getTitulo() );
        preparedStatement.setString( 4, t.getDescricao() );
        preparedStatement.setString( 5, t.getData() );
        preparedStatement.setInt( 6, t.getQuantidade() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void update(Vaga t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "UPDATE vaga SET ong_id = ?, titulo = ?, descricao = ?, data = ?, quantidade = ? WHERE id = ?";
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
        
        preparedStatement.setInt( 1, t.getOngId() );
        preparedStatement.setString( 2, t.getTitulo() );
        preparedStatement.setString( 3, t.getDescricao() );
        preparedStatement.setString( 4, t.getData() );
        preparedStatement.setInt( 5, t.getQuantidade() );
        preparedStatement.setInt( 6, t.getId() );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        preparedStatement.execute();
        
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void delete(Vaga t) throws Exception {
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        String dml = "DELETE FROM vaga WHERE id = ?";
        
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
    public Vaga getUnique(Object... values) throws Exception {
        
        Vaga resultado = null;
        
        String dql = "SELECT * FROM vaga WHERE id = ?";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        PreparedStatement preparedStatement = connection.prepareStatement(dql);
        
        preparedStatement.setInt( 1,  (int) values[0] );
        
        if( AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) {
            System.out.println(preparedStatement);
        }
        
        ResultSet resultSet = preparedStatement.executeQuery();
        
        boolean status = resultSet.next();
        
        if( status == true ) {
            
            resultado = new Vaga( (int) resultSet.getObject(1) );
            resultado.setOngId( (int) resultSet.getObject(2) );
            resultado.setTitulo( (String) resultSet.getObject(3) );
            resultado.setDescricao( (String) resultSet.getObject(4) );
            resultado.setData( resultSet.getObject(5).toString() );
            resultado.setQuantidade( (int) resultSet.getObject(6) );
            
        }
        
        resultSet.close();
        preparedStatement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

    @Override
    public ArrayList<Vaga> getAll() throws Exception {
        
        ArrayList<Vaga> resultado = new ArrayList<>();
        
        String dql = "SELECT * FROM vaga";
        
        Connection connection = DataBaseConnections.getInstance().getConnection();
        
        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery(dql);
        
        while( resultSet.next() ) {
            
            Vaga vaga = new Vaga( (int) resultSet.getObject(1) );
            vaga.setOngId( (int) resultSet.getObject(2) );
            vaga.setTitulo( (String) resultSet.getObject(3) );
            vaga.setDescricao( (String) resultSet.getObject(4) );
            vaga.setData( resultSet.getObject(5).toString() );
            vaga.setQuantidade( (int) resultSet.getObject(6) );
            
            resultado.add(vaga);
            
        }
        
        resultSet.close();
        statement.close();
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
    }

}
