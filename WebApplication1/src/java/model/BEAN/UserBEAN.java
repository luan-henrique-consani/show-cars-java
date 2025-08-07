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
public class UserBEAN {
    private int idUser;
    private String name;
    private String email;
    private String password;
    private String birth;
    private String cpf;
    private int fkAddress;

    public UserBEAN() {
    }

    public UserBEAN(int idUser, String name, String email, String password, String birth, String cpf, int fkAddress) {
        this.idUser = idUser;
        this.name = name;
        this.email = email;
        this.password = password;
        this.birth = birth;
        this.cpf = cpf;
        this.fkAddress = fkAddress;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getBirth() {
        return birth;
    }

    public void setBirth(String birth) {
        this.birth = birth;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getFkAddress() {
        return fkAddress;
    }

    public void setFkAddress(int fkAddress) {
        this.fkAddress = fkAddress;
    }
    
    
    
    
}
