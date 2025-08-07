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
import model.BEAN.UserBEAN;

/**
 *
 * @author Luan
 */
public class UserDAO {
    
    public void create(UserBEAN user){
        try{
            Connection connect = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = connect.prepareCall("INSERT INTO USER(NAME, EMAIL, PASSWORD, BIRTH, CPF) VALUES (?,?,?,?,?)");
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getBirth());
            stmt.setString(5, user.getCpf());
            stmt.executeUpdate();
            
            stmt.close();
            connect.close();
            System.out.println("Deu certo user!");
            
        }catch (SQLException e){
            System.out.println("Erro SQL create user: "+e);
        }
    }
    
}
