/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class SinhVien {
    private String masinhvien, hoten, email, sdt, ngaysinh, gioitinh, diachi, nguoilienhe, sdtnguoilienhe, sophong;
    private int namhoc;
    public SinhVien(){}

    public SinhVien(String masinhvien, String hoten, String email, String sdt, String ngaysinh, String gioitinh, int namhoc, String diachi, String nguoilienhe, String sdtnguoilienhe, String sophong) {
        this.masinhvien = masinhvien;
        this.hoten = hoten;
        this.email = email;
        this.sdt = sdt;
        this.ngaysinh = ngaysinh;
        this.gioitinh = gioitinh;
        this.diachi = diachi;
        this.nguoilienhe = nguoilienhe;
        this.sdtnguoilienhe = sdtnguoilienhe;
        this.sophong = sophong;
        this.namhoc = namhoc;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getNgaysinh() {
        return ngaysinh;
    }

    public void setNgaysinh(String ngaysinh) {
        this.ngaysinh = ngaysinh;
    }

    public String getGioitinh() {
        return gioitinh;
    }

    public void setGioitinh(String gioitinh) {
        this.gioitinh = gioitinh;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public String getNguoilienhe() {
        return nguoilienhe;
    }

    public void setNguoilienhe(String nguoilienhe) {
        this.nguoilienhe = nguoilienhe;
    }

    public String getSdtnguoilienhe() {
        return sdtnguoilienhe;
    }

    public void setSdtnguoilienhe(String sdtnguoilienhe) {
        this.sdtnguoilienhe = sdtnguoilienhe;
    }

    public String getSophong() {
        return sophong;
    }

    public void setSophong(String sophong) {
        this.sophong = sophong;
    }

    public int getNamhoc() {
        return namhoc;
    }

    public void setNamhoc(int namhoc) {
        this.namhoc = namhoc;
    }
    
   
}
