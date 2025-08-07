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
import model.BEAN.AddressBEAN;

/**
 *
 * @author Luan
 */
public class AddressDAO {
    
    public void create(AddressBEAN address){
        try{
            Connection connect = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = connect.prepareCall("INSERT INTO ADDRESS(ADDRESS, NUMBER, CEP, CITY) VALUES(?,?,?,?)");
            stmt.setString(1, address.getAddress());
            stmt.setInt(2, address.getNumber());
            stmt.setString(3, address.getCep());
            stmt.setString(4, address.getCity());
            stmt.executeUpdate();
            
            stmt.close();
            connect.close();
            System.out.println("Deu certo address!");
            
        }catch (SQLException e){
            System.out.println("Erro no SQL address: "+e);
        }
    }
    
}
