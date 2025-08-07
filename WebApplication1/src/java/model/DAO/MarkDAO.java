/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.DAO;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.BEAN.MarkBEAN;

/**
 *
 * @author Luan
 */
public class MarkDAO {
    
    public void create(MarkBEAN mark){
        try{
            Connection connect = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = connect.prepareCall("INSERT INTO MARK(MARK) VALUES (?)");
            stmt.setString(1, mark.getMark());
            stmt.executeUpdate();
            
            stmt.close();
            connect.close();
            System.out.println("Deu certo mark!");
            
        }catch (SQLException e){
            System.out.println("Erro SQL create mark: "+e);
        }
    }
    
}
