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
import model.BEAN.CarsBEAN;

/**
 *
 * @author Luan
 */
public class CarsDAO {
    
    public void create(CarsBEAN cars){
        try{
            Connection connect = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = connect.prepareCall("INSERT INTO CARS(NAME_CAR, PRICE, COLOR_CAR, FK_MARK, KILOMETERS, PLATE, PHOTO) VALUES (?,?,?,?,?,?,?)");
            stmt.setString(1, cars.getNameCars());
            stmt.setFloat(2,cars.getPrice());
            stmt.setString(3, cars.getColor());
            stmt.setInt(4, cars.getFkMark());
            stmt.setInt(5, cars.getKilometers());
            stmt.setString(6, cars.getPlate());
            stmt.setBytes(7, cars.getPhoto());
            stmt.executeUpdate();
            
            stmt.close();
            connect.close();
            System.out.println("Deu certo cars!");
        }catch (SQLException e){
            System.out.println("Erro SQL cars: "+e);
        }
    }
    
}
