/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model.BEAN;

/**
 *
 * @author Luan
 */
public class AddressBEAN {
    private int idAddress;
    private String address;
    private int number;
    private String cep;
    private String city;
    
    public AddressBEAN(){
        
    }

    public AddressBEAN(int idAddress, String address, int number, String cep, String city) {
        this.idAddress = idAddress;
        this.address = address;
        this.number = number;
        this.cep = cep;
        this.city = city;
    }

    public int getIdAddress() {
        return idAddress;
    }

    public void setIdAddress(int idAddress) {
        this.idAddress = idAddress;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    
    
    
}
