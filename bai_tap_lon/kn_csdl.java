/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon;

import bai_tap_lon.Model.Diennuoc;
import bai_tap_lon.Model.SinhVien;
import bai_tap_lon.Model.SuCo;
import bai_tap_lon.Model.ChuyenPhong;
import bai_tap_lon.Model.HoaDonn;
import bai_tap_lon.Model.Phong;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
public class kn_csdl {
    public static Connection kndl() throws SQLException {
        // Kết nối tới cơ sở dữ liệu MySQL
        String url = "jdbc:mysql://localhost:3306/qlkytucxa2";
        String user = "root";
        String password = ""; // Nếu MySQL có mật khẩu thì điền ở đây

        return DriverManager.getConnection(url, user, password);
    }
    public static List<SinhVien> findAll(){
        List<SinhVien> svList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from students";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                SinhVien sv = new SinhVien (
                       
                        resultSet.getString("ma_sv"),
                        resultSet.getString("ho_ten"),
                        resultSet.getString("email"),
                        resultSet.getString("sdt"),
                        resultSet.getString("ngay_sinh"),
                        resultSet.getString("gioi_tinh"),
                        resultSet.getInt("nam_hoc"),
                        resultSet.getString("dia_chi"),
                        resultSet.getString("nguoi_lien_he"),
                        resultSet.getString("sdt_nguoi_lien_he"),
                        resultSet.getString("sophong")
                        
                );
                svList.add(sv);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return svList;
    }
    
    public static void insertsinhvien(SinhVien sv) {
    Connection connection = null;
    PreparedStatement statement = null;
    
    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        
        // Lấy ma_phong từ bảng phong dựa trên sophong
        String getMaPhongSql = "SELECT ma_phong FROM phong WHERE sophong = ?";
        PreparedStatement getMaPhongStmt = connection.prepareStatement(getMaPhongSql);
        getMaPhongStmt.setString(1, sv.getSophong());
        ResultSet rs = getMaPhongStmt.executeQuery();
        
        int maPhong = -1; // Giá trị mặc định nếu không tìm thấy
        if (rs.next()) {
            maPhong = rs.getInt("ma_phong");
        }
        rs.close();
        getMaPhongStmt.close();

        // Chèn dữ liệu vào bảng students
        String sql = "INSERT INTO students (ma_sv, ho_ten, email, sdt, ngay_sinh, gioi_tinh, nam_hoc, dia_chi, nguoi_lien_he, sdt_nguoi_lien_he, sophong, ma_phong) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        statement = connection.prepareStatement(sql);
        
        statement.setString(1, sv.getMasinhvien());
        statement.setString(2, sv.getHoten());
        statement.setString(3, sv.getEmail());
        statement.setString(4, sv.getSdt());
        statement.setString(5, sv.getNgaysinh());
        statement.setString(6, sv.getGioitinh());
        statement.setInt(7, sv.getNamhoc());
        statement.setString(8, sv.getDiachi());
        statement.setString(9, sv.getNguoilienhe());
        statement.setString(10, sv.getSdtnguoilienhe());
        statement.setString(11, sv.getSophong());
        statement.setInt(12, maPhong); // Gán ma_phong

        statement.executeUpdate();
        
    } catch (java.sql.SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, e);
        }
    }
}
    public static void updateSinhVien(SinhVien sv){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE students SET ho_ten=?, email=?, sdt=?, ngay_sinh=?, gioi_tinh=?, nam_hoc=?, dia_chi=?, nguoi_lien_he=?, sdt_nguoi_lien_he=?, sophong=? WHERE ma_sv=?";
        System.out.println("→ Đang cập nhật sinh viên: " + sv.getMasinhvien());
        System.out.println("→ SQL gửi: " + sql);

        statement = connection.prepareCall(sql);
        statement.setString(1, sv.getHoten());
        statement.setString(2, sv.getEmail());
        statement.setString(3, sv.getSdt());
        statement.setString(4, sv.getNgaysinh());
        statement.setString(5, sv.getGioitinh());
        statement.setInt(6, sv.getNamhoc());
        statement.setString(7, sv.getDiachi());
        statement.setString(8, sv.getNguoilienhe());
        statement.setString(9, sv.getSdtnguoilienhe());
        statement.setString(10, sv.getSophong());
        statement.setString(11, sv.getMasinhvien());

        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deletesinhvien(String masinhvien){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2","root","");
            String sql = "delete from students where ma_sv =?";
            statement = connection.prepareCall(sql);
                    
                    statement.setString(1, masinhvien);
                    statement.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static List<SinhVien> findBysinhvien(String masinhvien, String hoten) {
    List<SinhVien> svList = new ArrayList<>();
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        // Xây dựng câu lệnh SQL động
        String sql = "SELECT * FROM students WHERE 1=1";
        if (!masinhvien.isEmpty()) {
            sql += " AND ma_sv LIKE ?";
        }
        if (!hoten.isEmpty()) {
            sql += " AND ho_ten LIKE ?";
        }

        statement = connection.prepareStatement(sql);
        int paramIndex = 1;
        if (!masinhvien.isEmpty()) {
            statement.setString(paramIndex++, "%" + masinhvien + "%");
        }
        if (!hoten.isEmpty()) {
            statement.setString(paramIndex++, "%" + hoten + "%");
        }

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            SinhVien sv = new SinhVien(
                    resultSet.getString("ma_sv"),
                    resultSet.getString("ho_ten"),
                    resultSet.getString("email"),
                    resultSet.getString("sdt"),
                    resultSet.getString("ngay_sinh"),
                    resultSet.getString("gioi_tinh"),
                    resultSet.getInt("nam_hoc"),
                    resultSet.getString("dia_chi"),
                    resultSet.getString("nguoi_lien_he"),
                    resultSet.getString("sdt_nguoi_lien_he"),
                    resultSet.getString("sophong")
            );
            svList.add(sv);
        }
        System.out.println("Số kết quả tìm thấy: " + svList.size()); // Kiểm tra số lượng
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    return svList;
}
    public static List<Diennuoc> findAll2(){
        List<Diennuoc> dnList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from diennuoc";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                Diennuoc dn = new Diennuoc (
                       
                        resultSet.getString("toanha"),
                        resultSet.getInt("tang"),
                        resultSet.getString("sophong"),
                        resultSet.getInt("thang"),
                        resultSet.getInt("nam"),
                        resultSet.getInt("sodiencu"),
                        resultSet.getInt("sodienmoi"),
                        resultSet.getInt("sonuoccu"),
                        resultSet.getInt("sonuocmoi"),
                        resultSet.getString("thanhtien")
                        
                );
                dnList.add(dn);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dnList;
    }
    
    public static void insertDienNuoc(Diennuoc dn){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "insert into diennuoc (toanha, tang, sophong, thang, nam, sodiencu, sodienmoi, sonuoccu, sonuocmoi, thanhtien ) values(?,?,?,?,?,?,?,?,?,?)";
            String tt = "Them thong tin thanh cong";
            statement = connection.prepareCall(sql);
            
                statement.setString(1, dn.getToanha());
                statement.setInt(2, dn.getTang());
                statement.setString(3, dn.getSophong());
                statement.setInt(4, dn.getThang());
                statement.setInt(5, dn.getNam());
                statement.setInt(6, dn.getSodiencu());
                statement.setInt(7, dn.getSodienmoi());
                statement.setInt(8, dn.getSonuoccu());
                statement.setInt(9, dn.getSonuocmoi());
                statement.setString(10, dn.getThanhtien());
                
                statement.execute();
            
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public static void updateDienNuoc(Diennuoc dn){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE diennuoc SET toanha=?, tang=?, sophong=?, thang=?, nam=?, sodiencu=?, sodienmoi=?, sonuoccu=?, sonuocmoi=?, thanhtien=? WHERE sophong=?";
        

        statement = connection.prepareCall(sql);
                statement.setString(1, dn.getToanha());
                statement.setInt(2, dn.getTang());
                statement.setString(3, dn.getSophong());
                statement.setInt(4, dn.getThang());
                statement.setInt(5, dn.getNam());
                statement.setInt(6, dn.getSodiencu());
                statement.setInt(7, dn.getSodienmoi());
                statement.setInt(8, dn.getSonuoccu());
                statement.setInt(9, dn.getSonuocmoi());
                statement.setString(10, dn.getThanhtien());
                statement.setString(11, dn.getSophong());

        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deleteDienNuoc(String sophong){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2","root","");
            String sql = "delete from diennuoc where sophong =?";
            statement = connection.prepareCall(sql);
                    
                    statement.setString(1, sophong);
                    statement.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static List<Diennuoc> findByDienNuoc(String sophong) {
        List<Diennuoc> dnList = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "select * from diennuoc where sophong like ? ";
            statement = connection.prepareCall(sql);
            statement.setString(1, "%" + sophong + "%");

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Diennuoc dn = new Diennuoc(
                       resultSet.getString("toanha"),
                        resultSet.getInt("tang"),
                        resultSet.getString("sophong"),
                        resultSet.getInt("thang"),
                        resultSet.getInt("nam"),
                        resultSet.getInt("sodiencu"),
                        resultSet.getInt("sodienmoi"),
                        resultSet.getInt("sonuoccu"),
                        resultSet.getInt("sonuocmoi"),
                        resultSet.getString("thanhtien")
                );
                dnList.add(dn);
            }
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return dnList;

    }
    
    public static List<Phong> findAll3(){
        List<Phong> pList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from phong";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                Phong p = new Phong (
                        resultSet.getInt("ma_phong"),
                        resultSet.getString("toanha"),
                        resultSet.getString("sophong"),
                        resultSet.getInt("tang"),
                        resultSet.getString("trangthai"),
                        resultSet.getInt("succhua"),
                        resultSet.getInt("giaphong"),
                        resultSet.getString("tiennghi")
                        
                        
                );
                pList.add(p);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pList;
    }
    
    public static void insertPhong(Phong p){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "insert into phong (toanha, sophong, tang, trangthai, succhua, giaphong, tiennghi ) values(?,?,?,?,?,?,?)";
            String tt = "Them thong tin thanh cong";
            statement = connection.prepareCall(sql);
            
                statement.setString(1, p.getToanha());
                statement.setString(2, p.getSophong());
                statement.setInt(3, p.getTang());
                statement.setString(4, p.getTrangthai());
                statement.setInt(5, p.getSucchua());
                statement.setInt(6, p.getGiaphong());
                statement.setString(7, p.getTiennghi());
                
                
                statement.execute();
            
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public static void updatePhong(Phong p){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE phong SET toanha=?, sophong=?, tang=?, trangthai=?, succhua=?, giaphong=?, tiennghi=? WHERE ma_phong=?";
        

        statement = connection.prepareCall(sql);
                statement.setString(1, p.getToanha());
                statement.setString(2, p.getSophong());
                statement.setInt(3, p.getTang());
                statement.setString(4, p.getTrangthai());
                statement.setInt(5, p.getSucchua());
                statement.setInt(6, p.getGiaphong());
                statement.setString(7, p.getTiennghi());
                 statement.setInt(8, p.getMa_phong());


        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deletephong(String so_phong){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2","root","");
            String sql = "delete from phong where sophong =?";
            statement = connection.prepareCall(sql);
                    
                    statement.setString(1, so_phong);
                    statement.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static List<Phong> findByPhong(String sophong) {
        List<Phong> pList = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "select * from phong where sophong like ? ";
            statement = connection.prepareCall(sql);
            statement.setString(1, "%" + sophong + "%");

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Phong p = new Phong(
                       resultSet.getInt("ma_phong"),
                        resultSet.getString("toanha"),
                        resultSet.getString("sophong"),
                        resultSet.getInt("tang"),
                        resultSet.getString("trangthai"),
                        resultSet.getInt("succhua"),
                        resultSet.getInt("giaphong"),
                        resultSet.getString("tiennghi")
                       
                );
                pList.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return pList;

    }
    
    
    public static List<HoaDonn> findAll4(){
        List<HoaDonn> hdList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from taohoadon";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                HoaDonn hd = new HoaDonn (
                        resultSet.getInt("ma_hoadon"),
                        resultSet.getInt("ma_phong"),
                        resultSet.getString("sophong"),
                        resultSet.getString("ma_sv"),
                        resultSet.getString("hoten"),
                        resultSet.getInt("thang"),
                        resultSet.getInt("nam"),
                        resultSet.getString("trangthai"),
                        resultSet.getString("hanthanhtoan"),
                        resultSet.getDouble("tiennha"),
                        resultSet.getDouble("tiendiennuoc"),
                        resultSet.getDouble("thanhtien")
                        
                        
                );
                hdList.add(hd);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return hdList;
    }
    
    public static void insertHoaDon(HoaDonn hd) throws ParseException{
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "insert into taohoadon (ma_phong, sophong, ma_sv, hoten, thang, nam, trangthai, hanthanhtoan,tiennha,tiendiennuoc,thanhtien ) values(?,?,?,?,?,?,?,?,?,?,?)";
            String tt = "Them thong tin thanh cong";
            statement = connection.prepareCall(sql);
            // Chuyển String sang java.sql.Date
           
            statement.setInt(1, hd.getMaphong());
            statement.setString(2, hd.getSophong());
            statement.setString(3, hd.getMasv());
            statement.setString(4, hd.getHoten());
            statement.setInt(5, hd.getThang());
            statement.setInt(6, hd.getNam());
            statement.setString(7, hd.getTrangthai());
            statement.setString(8, hd.getHanthanhtoan());
            statement.setDouble(9, hd.getTiennha());
            statement.setDouble(10, hd.getTiendiennuoc());
            statement.setDouble(11, hd.getThanhtien());
            


                statement.execute();
            
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    public static void updateHoaDon(HoaDonn hd){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE taohoadon SET ma_hoadon, sophong, ma_sv=?, hoten=?, thang=?, nam=?, trangthai=?, hanthanhtoan=?,tiennha=?,tiendiennuoc=?,thanhtien=?,ngaytao=? WHERE ma_hoadon=?";
        

        statement = connection.prepareCall(sql);
                
                statement.setString(1, hd.getSophong());
                statement.setString(2, hd.getMasv());
                statement.setString(3, hd.getHoten());
                statement.setInt(4, hd.getThang());
                statement.setInt(5, hd.getNam());
                statement.setString(6, hd.getTrangthai());
                statement.setString(7, hd.getHanthanhtoan());
                statement.setDouble(8, hd.getTiennha());
                statement.setDouble(9, hd.getTiendiennuoc());
                statement.setDouble(10, hd.getThanhtien());
                statement.setString(11, hd.getNgaytao());
                 statement.setInt(12, hd.getMahoadon());


        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deleteHoaDon(int mahoadon) {
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "DELETE FROM taohoadon WHERE ma_hoadon = ?";
        statement = connection.prepareStatement(sql);
        statement.setInt(1, mahoadon);
        statement.executeUpdate(); // executeUpdate là đúng nhất cho DELETE

        System.out.println("Xóa hóa đơn thành công!");

    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

    
        public static List<HoaDonn> findByHoaDon(String input) {
        List<HoaDonn> hdList = new ArrayList<>();
        Connection connection;
        PreparedStatement ps;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "SELECT * FROM taohoadon WHERE ma_sv LIKE ? ";
            ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + input + "%");


            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()) {
                HoaDonn hd = new HoaDonn(
                    resultSet.getInt("ma_hoadon"),
                    resultSet.getInt("ma_phong"),
                    resultSet.getString("sophong"),
                    resultSet.getString("ma_sv"),
                    resultSet.getString("hoten"),
                    resultSet.getInt("thang"),
                    resultSet.getInt("nam"),
                    resultSet.getString("trangthai"),
                    resultSet.getString("hanthanhtoan"),
                    resultSet.getDouble("tiennha"),
                    resultSet.getDouble("tiendiennuoc"),
                    resultSet.getDouble("thanhtien")
                );
                hdList.add(hd);
            }
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }

        return hdList;
    }

    
    
    public static List<ChuyenPhong> findAll5(){
        List<ChuyenPhong> cpList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from chuyentraphong";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                ChuyenPhong cp = new ChuyenPhong (
                        resultSet.getString("ma_sv"),
                        resultSet.getString("ho_ten"),
                        resultSet.getString("phonghientai"),
                        resultSet.getString("phongmoi"),
                        resultSet.getString("loaiyeucau"),
                        resultSet.getString("ngaythuchien"),
                        resultSet.getString("trangthai"),
                        resultSet.getString("ghichu")
                        
                        
                );
                cpList.add(cp);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return cpList;
    }
    
    public static boolean insertChuyenPhong(ChuyenPhong cp) {
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "INSERT INTO chuyentraphong (ma_sv, ho_ten, phonghientai, phongmoi, loaiyeucau, ngaythuchien, trangthai, ghichu) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        statement = connection.prepareCall(sql);

        statement.setString(1, cp.getMasinhvien());
        statement.setString(2, cp.getHoten());
        statement.setString(3, cp.getPhonghientai());
        statement.setString(4, cp.getPhongmoi());
        statement.setString(5, cp.getLoaiyeucau());
        statement.setString(6, cp.getNgaythuchien());
        statement.setString(7, cp.getTrangthai());
        statement.setString(8, cp.getGhichu());

        statement.execute();
        return true; // ✅ thêm thành công
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false; // ❌ thất bại
    }
}

    public static void updateChuyenPhong(ChuyenPhong cp){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE chuyentraphong SET ma_sv=?, ho_ten=?, phonghientai=?, phongmoi=?, loaiyeucau=?, ngaythuchien=?, trangthai=?, ghichu=? WHERE ma_sv=?";
        

        statement = connection.prepareCall(sql);
                
                statement.setString(1, cp.getMasinhvien());
                statement.setString(2, cp.getHoten());
                statement.setString(3, cp.getPhonghientai());
                statement.setString(4, cp.getPhongmoi());
                statement.setString(5, cp.getLoaiyeucau());
                statement.setString(6, cp.getNgaythuchien());
                statement.setString(7, cp.getTrangthai());
                statement.setString(8, cp.getGhichu());
                statement.setString(9, cp.getMasinhvien());
                


        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deleteChuyenPhong(String masinhvien){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2","root","");
            String sql = "delete from chuyentraphong where ma_sv =?";
            statement = connection.prepareCall(sql);
                    
                    statement.setString(1, masinhvien);
                    statement.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static List<ChuyenPhong> findByChuyenPhong(String masinhvien, String hoten) {
    List<ChuyenPhong> cpList = new ArrayList<>();
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        // Xây dựng câu lệnh SQL động
        String sql = "SELECT * FROM chuyentraphong WHERE 1=1";
        if (!masinhvien.isEmpty()) {
            sql += " AND ma_sv LIKE ?";
        }
        if (!hoten.isEmpty()) {
            sql += " AND ho_ten LIKE ?";
        }

        statement = connection.prepareStatement(sql);
        int paramIndex = 1;
        if (!masinhvien.isEmpty()) {
            statement.setString(paramIndex++, "%" + masinhvien + "%");
        }
        if (!hoten.isEmpty()) {
            statement.setString(paramIndex++, "%" + hoten + "%");
        }

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            ChuyenPhong cp = new ChuyenPhong(
                    resultSet.getString("ma_sv"),
                        resultSet.getString("ho_ten"),
                        resultSet.getString("phonghientai"),
                        resultSet.getString("phongmoi"),
                        resultSet.getString("loaiyeucau"),
                        resultSet.getString("ngaythuchien"),
                        resultSet.getString("trangthai"),
                        resultSet.getString("ghichu")
            );
            cpList.add(cp);
        }
        System.out.println("Số kết quả tìm thấy: " + cpList.size()); // Kiểm tra số lượng
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    return cpList;
}
    
    public static List<SuCo> findAll6(){
        List<SuCo> scList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root","");
            String sql = "select * from baocaosuco";
            System.out.println("Da ket noi voi csdl" + connection);
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                SuCo sc = new SuCo (
                        resultSet.getString("ma_sv"),
                        resultSet.getString("ho_ten"),
                        resultSet.getString("phonghientai"),
                        resultSet.getString("trangthai"),
                        resultSet.getString("loaisuco"),
                        resultSet.getString("nguoiphutrach"),
                        resultSet.getString("tensuco"),
                        resultSet.getString("mota")
                        
                        
                );
                scList.add(sc);
            }
        } catch (java.sql.SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return scList;
    }
    
    public static boolean insertSuCo(SuCo sc) {
    Connection connection = null;
    PreparedStatement statement = null;
    boolean result = false;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "INSERT INTO baocaosuco (ma_sv, ho_ten, phonghientai, trangthai, loaisuco, nguoiphutrach, tensuco, mota) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        statement = connection.prepareStatement(sql);

        statement.setString(1, sc.getMasinhvien());
        statement.setString(2, sc.getHoten());
        statement.setString(3, sc.getPhonghientai());
        statement.setString(4, sc.getTrangthai());
        statement.setString(5, sc.getLoaisuco());
        statement.setString(6, sc.getNguoiphutrach());
        statement.setString(7, sc.getTensuco());
        statement.setString(8, sc.getMota());

        int rowsInserted = statement.executeUpdate();
        result = rowsInserted > 0;

    } catch (SQLException ex) {
        ex.printStackTrace(); // hoặc log lỗi
    } finally {
        // Đóng kết nối an toàn
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    return result;
}

    public static void updateSuCo(SuCo sc){
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        String sql = "UPDATE baocaosuco SET ma_sv=?, ho_ten=?, phonghientai=?, trangthai=?, loaisuco=?, nguoiphutrach=?, tensuco=?, mota=? WHERE ma_sv=?";
        

        statement = connection.prepareCall(sql);
                
            statement.setString(1, sc.getMasinhvien());
            statement.setString(2, sc.getHoten());
            statement.setString(3, sc.getPhonghientai());
            statement.setString(4, sc.getTrangthai());
            statement.setString(5, sc.getLoaisuco());
            statement.setString(6, sc.getNguoiphutrach());
            statement.setString(7, sc.getTensuco());
            statement.setString(8, sc.getMota());
             statement.setString(9, sc.getMasinhvien());   


        // ✅ THÊM DÒNG NÀY
        int rowsAffected = statement.executeUpdate();
        System.out.println("→ Số dòng bị ảnh hưởng: " + rowsAffected);
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


    public static void deleteSuCo(String masinhvien){
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2","root","");
            String sql = "delete from baocaosuco where ma_sv =?";
            statement = connection.prepareCall(sql);
                    
                    statement.setString(1, masinhvien);
                    statement.execute();
            
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static List<SuCo> findBySuCo(String masinhvien, String hoten) {
    List<SuCo> scList = new ArrayList<>();
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
        // Xây dựng câu lệnh SQL động
        String sql = "SELECT * FROM baocaosuco WHERE 1=1";
        if (!masinhvien.isEmpty()) {
            sql += " AND ma_sv LIKE ?";
        }
        if (!hoten.isEmpty()) {
            sql += " AND ho_ten LIKE ?";
        }

        statement = connection.prepareStatement(sql);
        int paramIndex = 1;
        if (!masinhvien.isEmpty()) {
            statement.setString(paramIndex++, "%" + masinhvien + "%");
        }
        if (!hoten.isEmpty()) {
            statement.setString(paramIndex++, "%" + hoten + "%");
        }

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            SuCo sc = new SuCo(
                        resultSet.getString("ma_sv"),
                        resultSet.getString("ho_ten"),
                        resultSet.getString("phonghientai"),
                        resultSet.getString("trangthai"),
                        resultSet.getString("loaisuco"),
                        resultSet.getString("nguoiphutrach"),
                        resultSet.getString("tensuco"),
                        resultSet.getString("mota")
            );
            scList.add(sc);
        }
        System.out.println("Số kết quả tìm thấy: " + scList.size()); // Kiểm tra số lượng
    } catch (SQLException ex) {
        Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        try {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        } catch (SQLException ex) {
            Logger.getLogger(kn_csdl.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    return scList;
    }
}

