/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package framework.dao;
import framework.config.AppConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;


public class DataBaseConnections{
     
    private static DataBaseConnections singleton; 
    private ArrayList<Connection> pool;
    //aqui poso colocar um limite de pool 
    
    private DataBaseConnections() { 
        pool = new ArrayList<>(); 
    }
    public static DataBaseConnections getInstance() { 
        if ( singleton == null) { 
            singleton = new DataBaseConnections(); 
        }
        return singleton; 
    }
    
    public synchronized Connection getConnection () throws SQLException { 
        Connection connection = DriverManager.getConnection( 
            AppConfig.getInstance().getConfig("database","url"), 
                //jdbc:mysql://localhost:3307/sgcm_bd_ref
            AppConfig.getInstance().getConfig("database","user"),
            AppConfig.getInstance().getConfig("database","password") );
       
       // adicionei aqui minha conexao 
       pool.add(connection);
       return connection;
       
    }
    public synchronized void closeConnection (Connection connection) throws SQLException { 
        
        if( connection != null ){ 
            
            if (pool.contains(connection) ) { 
                pool.remove(connection); 
            }
            if (connection.isClosed() == false ) { 
                connection.close();
            }
        }
    }
    public synchronized void closeAllConnections() throws SQLException { 
        for(Connection connection : pool) { 
            if( ( connection != null ) && 
                ( connection.isClosed() == false ) ) { 
                connection.close();
            }
                
            //aqui fechamos tudo para dps dar um remove
            //pool.remove(connection); 
            //se eu to fechando tudo e ao mesmo tempo alguem pede uma conexao, minha pool fica incosistente, vou limpar uma pool de alguem que tinha acabado de criar, nao fica persistente na pool 
        }
        pool.clear(); 
    }
    
}