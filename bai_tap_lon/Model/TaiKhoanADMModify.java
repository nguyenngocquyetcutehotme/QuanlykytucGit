package bai_tap_lon.Model;

///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package bai_tap_lon;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//
///**
// *
// * @author QUANG TRUNG
// */
//public class TaiKhoanADMModify {
//    
//    public static List<TaiKhoanADM> findAllHoadon(){
//        List<TaiKhoanADM> tkadmList = new ArrayList<>();
//        Connection connection = null;
//        Statement statement = null;
//        
//        try {
//            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa","root","");
//            String sql = "select * from taikhoanadm";
//            System.out.println("Da ket noi voi : " + connection);
//            statement = connection.createStatement();
//            ResultSet resultset = statement.executeQuery(sql);
//            while(resultset.next()){
//                TaiKhoanADM tk = new TaiKhoanADM( 
//               
//                resultset.getString("maadm"),
//                resultset.getString("sdtadm"),
//                resultset.getString("mkadm")
//                );
//                tkadmList.add(tk);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(TaiKhoanADMModify.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return tkadmList;
//    }
//    
//    public static void updateHoadon(TaiKhoanADM tk){
//        Connection connection = null;
//        PreparedStatement statement = null;
//        
//        try {
//            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa","root","");
//            String sql = "update taikhoanadm set tenmon = ?, dongia = ?, soluong=?, tienvanchuyen=?, khoangcach=? ,thanhtien=? where id =?";
//            statement = connection.prepareCall(sql);
//                    statement.setString(1, du.getTenmon());
//                    statement.setInt(2, du.getDongia());
//                    statement.setInt(3, du.getSoluong());
//                    statement.setInt(4, du.getTienvanchuyen());
//                    statement.setFloat(5, du.getKhoangcach());
//                    statement.setInt(6, du.getThanhtien());
//                    statement.setInt(7, du.getId());
//                    statement.execute();
//            
//        } catch (SQLException ex) {
//            Logger.getLogger(DoUongModify.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//}
