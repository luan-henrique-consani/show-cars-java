    /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Luan
 */
public class Conexao {
    
    private static String url = "jdbc:mysql://localhost:3306/showcars?useSSL=false";
    private static String user = "root";
    private static String password = "root";
    private static String driver = "com.mysql.cj.jdbc.Driver";
    
    public static Connection conectar(){
        Connection connect = null;
        try{
            Class.forName(driver);
            connect = DriverManager.getConnection(url, user, password);
            return connect;
        }catch (Exception e){
            System.out.println("Erro: "+e);
            return null;
        }
        
    }
    
}
