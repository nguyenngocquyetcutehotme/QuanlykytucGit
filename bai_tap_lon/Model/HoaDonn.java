/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class HoaDonn {
    private int mahoadon;
    private String sophong, masv, hoten, trangthai, ngaytao,hanthanhtoan;
    private int thang, nam, maphong;
    private double tiennha, tiendiennuoc, thanhtien;
    
    public HoaDonn(){}

    public HoaDonn(int mahoadon,int maphong, String sophong, String masv, String hoten, int thang, int nam, String trangthai, String hanthanhtoan, double tiennha, double tiendiennuoc, double thanhtien) {
        this.mahoadon = mahoadon;
        this.sophong = sophong;
        this.masv = masv;
        this.hoten = hoten;
        this.trangthai = trangthai;
        this.hanthanhtoan = hanthanhtoan;
        this.thang = thang;
        this.nam = nam;
        this.maphong = maphong;
        this.tiennha = tiennha;
        this.tiendiennuoc = tiendiennuoc;
        this.thanhtien = thanhtien;
    }
    
    public HoaDonn(String sophong, String masv, String hoten, int thang, int nam, String trangthai, String hanthanhtoan, double tiennha, double tiendiennuoc, double thanhtien, String ngaytao) {
       this.sophong = sophong;
      this.masv = masv;
       this.hoten = hoten;
        this.trangthai = trangthai;
        this.ngaytao = ngaytao;
      this.thang = thang;
        this.nam = nam;
       this.hanthanhtoan = hanthanhtoan;
      this.tiennha = tiennha;
       this.tiendiennuoc = tiendiennuoc;
       this.thanhtien = thanhtien;
   }

    public HoaDonn(String sophong, String masv, String hoten, String trangthai, String ngaytao, String hanthanhtoan, int thang, int nam, int maphong, double tiennha, double tiendiennuoc, double thanhtien) {
        this.sophong = sophong;
        this.masv = masv;
        this.hoten = hoten;
      this.trangthai = trangthai;
       this.ngaytao = ngaytao;
        this.hanthanhtoan = hanthanhtoan;
        this.thang = thang;
        this.nam = nam;
        this.maphong = maphong;
        this.tiennha = tiennha;
        this.tiendiennuoc = tiendiennuoc;
        this.thanhtien = thanhtien;
    }
     public HoaDonn(String sophong, String masv, String hoten, int thang, int nam, String trangthai, String hanthanhtoan, double tiennha, double tiendiennuoc, double thanhtien) {
        this.sophong = sophong;
        this.masv = masv;
        this.hoten = hoten;
       this.trangthai = trangthai;
        this.hanthanhtoan = hanthanhtoan;
        this.thang = thang;
        this.nam = nam;
        this.tiennha = tiennha;
        this.tiendiennuoc = tiendiennuoc;
        this.thanhtien = thanhtien;
    }
     
     public HoaDonn(int maphong, String sophong, String masv, String hoten, int thang, int nam, String trangthai, String hanthanhtoan, double tiennha, double tiendiennuoc, double thanhtien) {
        this.sophong = sophong;
        this.masv = masv;
        this.hoten = hoten;
        this.trangthai = trangthai;
        this.hanthanhtoan = hanthanhtoan;
        this.thang = thang;
        this.nam = nam;
        this.tiennha = tiennha;
        this.tiendiennuoc = tiendiennuoc;
        this.thanhtien = thanhtien;
        this.maphong = maphong;   
    }

    public int getMahoadon() {
        return mahoadon;
    }

    public void setMahoadon(int mahoadon) {
        this.mahoadon = mahoadon;
    }
    
    public int getMaphong() {
        return maphong;
    }

    public void setMaphong(int maphong) {
        this.maphong = maphong;
    }
    
    public String getSophong() {
        return sophong;
    }

    public void setSophong(String sophong) {
        this.sophong = sophong;
    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getNgaytao() {
        return ngaytao;
    }

    public void setNgaytao(String ngaytao) {
        this.ngaytao = ngaytao;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public String getHanthanhtoan() {
        return hanthanhtoan;
    }

    public void setHanthanhtoan(String hanthanhtoan) {
        this.hanthanhtoan = hanthanhtoan;
    }

    public double getTiennha() {
        return tiennha;
    }

    public void setTiennha(double tiennha) {
        this.tiennha = tiennha;
    }

    public double getTiendiennuoc() {
        return tiendiennuoc;
    }

    public void setTiendiennuoc(double tiendiennuoc) {
        this.tiendiennuoc = tiendiennuoc;
    }

    public double getThanhtien() {
        return thanhtien;
    }

    public void setThanhtien(double thanhtien) {
        this.thanhtien = thanhtien;
    }
    
}
