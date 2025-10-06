/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class Diennuoc {
    private String toanha,sophong;
    private int thang,nam,tang,sodiencu,sodienmoi,sonuoccu,sonuocmoi;
    private String thanhtien;

    public Diennuoc() {
    }

    public Diennuoc(String toanha,int tang, String sophong, int thang, int nam,  int sodiencu, int sodienmoi, int sonuoccu, int sonuocmoi, String thanhtien) {
        this.toanha = toanha;
        this.sophong = sophong;
        this.thang = thang;
        this.nam = nam;
        this.tang = tang;
        this.sodiencu = sodiencu;
        this.sodienmoi = sodienmoi;
        this.sonuoccu = sonuoccu;
        this.sonuocmoi = sonuocmoi;
        this.thanhtien = thanhtien;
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

    public int getTang() {
        return tang;
    }

    public void setTang(int tang) {
        this.tang = tang;
    }

    public int getSodiencu() {
        return sodiencu;
    }

    public void setSodiencu(int sodiencu) {
        this.sodiencu = sodiencu;
    }

    public int getSodienmoi() {
        return sodienmoi;
    }

    public void setSodienmoi(int sodienmoi) {
        this.sodienmoi = sodienmoi;
    }

    public int getSonuoccu() {
        return sonuoccu;
    }

    public void setSonuoccu(int sonuoccu) {
        this.sonuoccu = sonuoccu;
    }

    public int getSonuocmoi() {
        return sonuocmoi;
    }

    public void setSonuocmoi(int sonuocmoi) {
        this.sonuocmoi = sonuocmoi;
    }

    public String getThanhtien() {
        return thanhtien;
    }

    public void setThanhtien(String thanhtien) {
        this.thanhtien = thanhtien;
    }

    
  
    
    
}
