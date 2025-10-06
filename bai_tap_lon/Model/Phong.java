/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class Phong {
    private int ma_phong;
    private String toanha, sophong, trangthai, tiennghi;
    private int tang, succhua, giaphong;
    
    public Phong(){}

    public Phong(int ma_phong, String toanha, String sophong, int tang, String trangthai, int succhua, int giaphong, String tiennghi) {
        this.ma_phong = ma_phong;
        this.toanha = toanha;
        this.sophong = sophong;
        this.trangthai = trangthai;
        this.tiennghi = tiennghi;
        this.tang = tang;
        this.succhua = succhua;
        this.giaphong = giaphong;
    }

    public Phong(String toanha, String sophong, int tang, String trangthai, int succhua, int giaphong, String tiennghi) {
        this.toanha = toanha;
        this.sophong = sophong;
        this.trangthai = trangthai;
        this.tiennghi = tiennghi;
        this.tang = tang;
        this.succhua = succhua;
        this.giaphong = giaphong;
    }

    public int getMa_phong() {
        return ma_phong;
    }

    public void setMa_phong(int ma_phong) {
        this.ma_phong = ma_phong;
    }

    public String getToanha() {
        return toanha;
    }

    public void setToanha(String toanha) {
        this.toanha = toanha;
    }

    public String getSophong() {
        return sophong;
    }

    public void setSophong(String sophong) {
        this.sophong = sophong;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getTiennghi() {
        return tiennghi;
    }

    public void setTiennghi(String tiennghi) {
        this.tiennghi = tiennghi;
    }

    public int getTang() {
        return tang;
    }

    public void setTang(int tang) {
        this.tang = tang;
    }

    public int getSucchua() {
        return succhua;
    }

    public void setSucchua(int succhua) {
        this.succhua = succhua;
    }

    public int getGiaphong() {
        return giaphong;
    }

    public void setGiaphong(int giaphong) {
        this.giaphong = giaphong;
    }
    
}
