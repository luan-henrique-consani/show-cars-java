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
public class markBEAN {
    private int idMark;
    private String mark;

    public markBEAN() {
    }

    public markBEAN(int idMark, String mark) {
        this.idMark = idMark;
        this.mark = mark;
    }

    public int getIdMark() {
        return idMark;
    }

    public void setIdMark(int idMark) {
        this.idMark = idMark;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }
    
    
}
