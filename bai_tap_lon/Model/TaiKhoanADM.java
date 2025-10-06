/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

/**
 *
 * @author QUANG TRUNG
 */
public class TaiKhoanADM {
    private String maadm, sdtadm, mkadm;
    public TaiKhoanADM(){}

    public TaiKhoanADM(String maadm, String sdtadm, String mkadm) {
        this.maadm = maadm;
        this.sdtadm = sdtadm;
        this.mkadm = mkadm;
    }
    
    public String getMaadm() {
        return maadm;
    }

    public void setMaadm(String maadm) {
        this.maadm = maadm;
    }

    public String getSdtadm() {
        return sdtadm;
    }

    public void setSdtadm(String sdtadm) {
        this.sdtadm = sdtadm;
    }

    public String getMkadm() {
        return mkadm;
    }

    public void setMkadm(String mkadm) {
        this.mkadm = mkadm;
    }
    
}
