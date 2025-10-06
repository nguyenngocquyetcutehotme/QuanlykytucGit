/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class SuCo {
    private String masinhvien, hoten, phonghientai, trangthai, loaisuco, nguoiphutrach, tensuco, mota;
    public SuCo(){}

    public SuCo(String masinhvien, String hoten, String phonghientai, String trangthai, String loaisuco, String nguoiphutrach, String tensuco, String mota) {
        this.masinhvien = masinhvien;
        this.hoten = hoten;
        this.phonghientai = phonghientai;
        this.trangthai = trangthai;
        this.loaisuco = loaisuco;
        this.nguoiphutrach = nguoiphutrach;
        this.tensuco = tensuco;
        this.mota = mota;
    }

    public String getMasinhvien() {
        return masinhvien;
    }

    public void setMasinhvien(String masinhvien) {
        this.masinhvien = masinhvien;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public String getPhonghientai() {
        return phonghientai;
    }

    public void setPhonghientai(String phonghientai) {
        this.phonghientai = phonghientai;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getLoaisuco() {
        return loaisuco;
    }

    public void setLoaisuco(String loaisuco) {
        this.loaisuco = loaisuco;
    }

    public String getNguoiphutrach() {
        return nguoiphutrach;
    }

    public void setNguoiphutrach(String nguoiphutrach) {
        this.nguoiphutrach = nguoiphutrach;
    }

    public String getTensuco() {
        return tensuco;
    }

    public void setTensuco(String tensuco) {
        this.tensuco = tensuco;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
    }
    
}
