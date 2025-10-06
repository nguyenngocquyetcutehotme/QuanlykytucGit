/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai_tap_lon.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import java.sql.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JComboBox;

public class CBB {
    public static void populateSophongComboBox(JComboBox<String> comboBox) {
        List<String> sophongList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "SELECT DISTINCT sophong FROM phong WHERE sophong IS NOT NULL";
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                sophongList.add(resultSet.getString("sophong"));
            }

            // Xóa các mục cũ và thêm danh sách mới vào JComboBox
            comboBox.removeAllItems();
            for (String sophong : sophongList) {
                comboBox.addItem(sophong);
            }
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(CBB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                java.util.logging.Logger.getLogger(CBB.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }
    }
    public static void populateOccupiedSophongComboBox(JComboBox<String> comboBox) {
        List<String> sophongList = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
            String sql = "SELECT DISTINCT sophong FROM phong WHERE trangthai = 'Có người ở' AND sophong IS NOT NULL";
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                sophongList.add(resultSet.getString("sophong"));
            }

            comboBox.removeAllItems();
            for (String sophong : sophongList) {
                comboBox.addItem(sophong);
            }
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(CBB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                java.util.logging.Logger.getLogger(CBB.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }
    }
   
}