/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.BEAN;

import java.util.Base64;

/**
 *
 * @author Luan
 */
public class CarsBEAN {
    private int idCars;
    private String nameCars;
    private float price;
    private String color;
    private int fkMark;
    private int kilometers;
    private String plate;
    private byte[] photo;

    public CarsBEAN() {
    }
    
        public String getImgBase64() {
        if (photo != null) {
            return Base64.getEncoder().encodeToString(photo);
        } else {
            return "";
        }
    }

    public CarsBEAN(int idCars, String nameCars, float price, String color, int fkMark, int kilometers, String plate, byte[] photo) {
        this.idCars = idCars;
        this.nameCars = nameCars;
        this.price = price;
        this.color = color;
        this.fkMark = fkMark;
        this.kilometers = kilometers;
        this.plate = plate;
        this.photo = photo;
    }

    public int getIdCars() {
        return idCars;
    }

    public void setIdCars(int idCars) {
        this.idCars = idCars;
    }

    public String getNameCars() {
        return nameCars;
    }

    public void setNameCars(String nameCars) {
        this.nameCars = nameCars;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getFkMark() {
        return fkMark;
    }

    public void setFkMark(int fkMark) {
        this.fkMark = fkMark;
    }

    public int getKilometers() {
        return kilometers;
    }

    public void setKilometers(int kilometers) {
        this.kilometers = kilometers;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }
    
    
}
