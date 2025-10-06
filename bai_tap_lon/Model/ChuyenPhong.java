/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class ChuyenPhong {
    private String masinhvien, hoten, phonghientai, phongmoi, loaiyeucau, ngaythuchien, trangthai, ghichu;
    public ChuyenPhong(){}
    public ChuyenPhong(String masinhvien, String hoten, String phonghientai, String phongmoi, String loaiyeucau, String ngaythuchien, String trangthai, String ghichu) {
        this.masinhvien = masinhvien;
        this.hoten = hoten;
        this.phonghientai = phonghientai;
        this.phongmoi = phongmoi;
        this.loaiyeucau = loaiyeucau;
        this.ngaythuchien = ngaythuchien;
        this.trangthai = trangthai;
        this.ghichu = ghichu;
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

    public String getPhongmoi() {
        return phongmoi;
    }

    public void setPhongmoi(String phongmoi) {
        this.phongmoi = phongmoi;
    }

    public String getLoaiyeucau() {
        return loaiyeucau;
    }

    public void setLoaiyeucau(String loaiyeucau) {
        this.loaiyeucau = loaiyeucau;
    }

    public String getNgaythuchien() {
        return ngaythuchien;
    }

    public void setNgaythuchien(String ngaythuchien) {
        this.ngaythuchien = ngaythuchien;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getGhichu() {
        return ghichu;
    }

    public void setGhichu(String ghichu) {
        this.ghichu = ghichu;
    }
    
}
