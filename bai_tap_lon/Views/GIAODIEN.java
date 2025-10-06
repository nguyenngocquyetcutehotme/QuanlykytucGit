/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package bai_tap_lon.Views;

import bai_tap_lon.Model.CBB;
import bai_tap_lon.Model.ChiTietLichDat;
import bai_tap_lon.Model.Diennuoc;
import bai_tap_lon.Model.SinhVien;
import bai_tap_lon.Model.SuCo;
import bai_tap_lon.Model.ChuyenPhong;
import bai_tap_lon.Model.HoaDonn;
import bai_tap_lon.Model.Phong;
import bai_tap_lon.kn_csdl;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import java.awt.BorderLayout;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
/**
 *
 * @author Admin
 */
public class GIAODIEN extends javax.swing.JFrame {
    
    DefaultTableModel tableModel;
    private ItemListener itemListenerHoTen;

    List<HoaDonn> hdList = new ArrayList<>();
    List<SinhVien> svList = new ArrayList<>();
    List<Diennuoc> dnList = new ArrayList<>();
    List<Phong> pList = new ArrayList<>();
    List<ChuyenPhong> cpList = new ArrayList<>();
    List<SuCo> scList = new ArrayList<>();
    private final String[] allPhong = {
        "A101", "A102", "A103", "A104", "A105",
        "A201", "A202", "A203", "A204", "A205",
        "A301", "A302", "A303", "A304", "A305",
        "B101", "B102", "B103", "B104", "B105",
        "B201", "B202", "B203", "B204", "B205",
        "B301", "B302", "B303", "B304", "B305",
        "C101", "C102", "C103", "C104", "C105",
        "C201", "C202", "C203", "C204", "C205",
        "C301", "C302", "C303", "C304", "C305",};
    private final String[] allPhong3 = {
        "A101", "A102", "A103", "A104", "A105",
        "A201", "A202", "A203", "A204", "A205",
        "A301", "A302", "A303", "A304", "A305",
        "B101", "B102", "B103", "B104", "B105",
        "B201", "B202", "B203", "B204", "B205",
        "B301", "B302", "B303", "B304", "B305",
        "C101", "C102", "C103", "C104", "C105",
        "C201", "C202", "C203", "C204", "C205",
        "C301", "C302", "C303", "C304", "C305",};
    private final String[] allPhong4 = {
        "A101", "A102", "A103", "A104", "A105",
        "A201", "A202", "A203", "A204", "A205",
        "A301", "A302", "A303", "A304", "A305",
        "B101", "B102", "B103", "B104", "B105",
        "B201", "B202", "B203", "B204", "B205",
        "B301", "B302", "B303", "B304", "B305",
        "C101", "C102", "C103", "C104", "C105",
        "C201", "C202", "C203", "C204", "C205",
        "C301", "C302", "C303", "C304", "C305",};

    /**
     * Creates new form GIAODIEN
     */
    public GIAODIEN() {

        initComponents();
        
        ItemListener itemListenerHoTen = new ItemListener() {
    public void itemStateChanged(ItemEvent e) {
        if (isLoading) return; // Nếu đang load -> bỏ qua

        if (e.getStateChange() == ItemEvent.SELECTED) {
            String hoTen = (String) cbbHoTen4.getSelectedItem();
            // Bố xử lý ở đây: ví dụ tra mã sinh viên theo họ tên và hiển thị
            System.out.println("Đã chọn: " + hoTen);
            // Gợi ý: gọi SQL SELECT để lấy ma_sv từ ho_ten, rồi set vào txtMaSV4
        }
    }
};


        
        CBB.populateSophongComboBox(cbbSoPhong);
        CBB.populateOccupiedSophongComboBox(cbbSoPhong2);
        CBB.populateOccupiedSophongComboBox(cbbSoPhong4);
        ChartPanel chart1 = new ChartPanel(createDoanhThuChart());
        ChartPanel chart2 = new ChartPanel(createTyleLapDayChart());
        
// Cho phép tự co giãn
        chart1.setPreferredSize(new Dimension(jPanel51.getWidth(), jPanel51.getHeight()));
        chart2.setPreferredSize(new Dimension(jPanel50.getWidth(), jPanel50.getHeight()));

// Gán layout đúng nếu cần
        jPanel51.setLayout(new BorderLayout());
        jPanel50.setLayout(new BorderLayout());

// Gắn biểu đồ vào đúng panel
        jPanel51.add(chart1, BorderLayout.CENTER);
        jPanel50.add(chart2, BorderLayout.CENTER);

// Làm mới giao diện
        jPanel51.revalidate();
        jPanel51.repaint();
        jPanel50.revalidate();
        jPanel50.repaint();

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);
        setLocationRelativeTo(null);

        setSize(1525, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        jPanel4.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent evt) {

            }
        });

        cbbSoPhong.addItemListener(e -> xuLyChonPhongThangNam());
        cbbThang4.addItemListener(e -> xuLyChonPhongThangNam());
        cbbNam4.addItemListener(e -> xuLyChonPhongThangNam());

        cbbToaNha2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong();
            }
        });

        cbbTang2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong();
            }

        });

        cbbToaNha3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong2();
            }
        });

        cbbTang3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong2();
            }

        });

        cbbToaNha4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong4();
            }
        });

        cbbTang4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                capNhatSoPhong4();
            }

        });
        updateDashboardLabels();
        updateDashboardLabels2();
        updateTyLeLapDay();
        updateDashboardLabels3();
        btnXemTruoc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String toaNha = cbbToaNha4.getSelectedItem().toString();
                String soPhong = cbbSoPhong4.getSelectedItem().toString();
                String tang = cbbTang4.getSelectedItem().toString();
                String thang = cbbThang4.getSelectedItem().toString();
                String nam = cbbNam4.getSelectedItem().toString();
                String trangThai = cbbTrangThai4.getSelectedItem().toString();
                String hanThanhToan = cbbHanThanhToan4.getSelectedItem().toString();

                // Làm sạch dữ liệu
                String tienNha = txtTienNha4.getText().replaceAll("[^\\d]", ""); // "925000"
                String tienDienNuoc = txtTienDienNuoc4.getText().replaceAll("[^\\d]", "");
                String thanhTien = txtThanhTien4.getText().replaceAll("[^\\d]", "");

                String masv = "";
                String hoten = "";

                try {
                    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
                    String sql = "SELECT ma_sv, ho_ten FROM students WHERE sophong = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, soPhong);
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        masv = rs.getString("ma_sv");
                        hoten = rs.getString("ho_ten");
                    }

                    rs.close();
                    ps.close();
                    conn.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                // Gọi form hóa đơn và truyền dữ liệu sang
                Hoadon hd = new Hoadon(
                        toaNha, soPhong, tang, thang, nam, trangThai, hanThanhToan,
                        tienNha, tienDienNuoc, thanhTien, masv, hoten
                );
                hd.setVisible(true);

            }
        });

        cbbSoPhong4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String phong = (String) cbbSoPhong4.getSelectedItem();
                layThongTinSinhVien(phong);  // Gọi hàm xử lý DB
            }
        });

        showChuyenPhong();
        showSuCo();
        showHoaDon();
        capNhatSoLieuChuyenPhong2();
        updateSoLuongSuCo();

    }
private boolean isLoading = false;

    public void updateSoLuongSuCo() {
        int choXuLy = 0;
        int dangXuLy = 0;
        int hoanThanh = 0;
        int khanCap = 0;

        List<SuCo> danhSachSuCo = kn_csdl.findAll6(); // Lấy toàn bộ danh sách

        for (SuCo sc : danhSachSuCo) {
            String trangThai = sc.getTrangthai().trim().toLowerCase();
            if (trangThai.equalsIgnoreCase("chờ xử lý")) {
                choXuLy++;
            } else if (trangThai.equals("đang xử lý")) {
                dangXuLy++;
            } else if (trangThai.equalsIgnoreCase("hoàn thành")) {
                hoanThanh++;
            }

            // Nếu trạng thái KHẨN CẤP nằm trong cột trạng thái:
            if (trangThai.equals("khẩn cấp")) {
                khanCap++;
            }

            // Trường hợp KHẨN CẤP là do loại sự cố:
            // String loai = sc.getLoaisuco().trim().toLowerCase();
            // if (loai.contains("khẩn cấp")) khanCap++;
        }

        // Cập nhật lên label
        lblChoXuLy.setText(String.valueOf(choXuLy));
        lblDangXuLy.setText(String.valueOf(dangXuLy));
        lblHoanThanh2.setText(String.valueOf(hoanThanh));
        lblKhanCap.setText(String.valueOf(khanCap));
    }

    private JFreeChart createDoanhThuChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", ""); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT thang, doanhthu FROM thongke_thang ORDER BY thang ASC")) {

            while (rs.next()) {
                dataset.addValue(rs.getDouble("doanhthu"), "Doanh thu", "T" + rs.getInt("thang"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ChartFactory.createBarChart(
                "Doanh thu 6 tháng", "Tháng", "Doanh thu",
                dataset
        );
    }

    private JFreeChart createTyleLapDayChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", ""); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT thang, tylelapday FROM thongke_thang ORDER BY thang ASC")) {

            while (rs.next()) {
                dataset.addValue(rs.getDouble("tylelapday") * 100, "Tỷ lệ", "T" + rs.getInt("thang"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ChartFactory.createBarChart(
                "Tỷ lệ lấp đầy", "Tháng", "Tỷ lệ (%)",
                dataset
        );
    }

    private void layThongTinSinhVien(String maPhong) {
    String sql = "SELECT ma_sv, ho_ten, ma_phong FROM students WHERE sophong = ?";

try (
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");
    PreparedStatement stmt = conn.prepareStatement(sql);
) {
    isLoading = true; // BẮT ĐẦU TẠM KHÔNG CHO itemStateChanged CHẠY
    cbbHoTen4.removeItemListener(itemListenerHoTen);

    stmt.setString(1, maPhong);
    ResultSet rs = stmt.executeQuery();

    cbbHoTen4.removeAllItems();
    txtMaSV4.setText("");
    txtMaPhong4.setText("");

    boolean hasData = false;
    while (rs.next()) {
        String masv = rs.getString("ma_sv");
        String hoten = rs.getString("ho_ten");
        String maphong = rs.getString("ma_phong");

        boolean existed = false;
        for (int i = 0; i < cbbHoTen4.getItemCount(); i++) {
            if (hoten.equals(cbbHoTen4.getItemAt(i))) {
                existed = true;
                break;
            }
        }
        if (!existed) {
            cbbHoTen4.addItem(hoten);
        }

        if (!hasData) {
            txtMaSV4.setText(masv);
            txtMaPhong4.setText(maphong);
            hasData = true;
        }
    }

    if (!hasData) {
        cbbHoTen4.addItem("");
    }

} catch (SQLException ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(null, "Lỗi khi tải danh sách sinh viên: " + ex.getMessage());
} finally {
    isLoading = false; // CHO PHÉP XỬ LÝ SỰ KIỆN LẠI
    cbbHoTen4.addItemListener(itemListenerHoTen);
}

}




private void xuLyChonPhongThangNam() {
    String phong = cbbSoPhong4.getSelectedItem().toString();
    int thang = Integer.parseInt(cbbThang4.getSelectedItem().toString());
    int nam = Integer.parseInt(cbbNam4.getSelectedItem().toString());

    // Populate student names in combobox
    layThongTinSinhVien(phong);

    // Lấy dữ liệu
    int giaPhong = layGiaPhong(phong);
    int tienDienNuoc = layTienDienNuoc(phong, thang, nam);
    int thanhTien = giaPhong + tienDienNuoc;
    double vat = thanhTien * 0.1;
    double tongcong = thanhTien + vat;

    // Không định dạng dấu phẩy, chỉ hiển thị số nguyên/thực cơ bản
    txtTienNha4.setText(String.valueOf(giaPhong));
    txtTienDienNuoc4.setText(String.valueOf(tienDienNuoc));
    txtThanhTien4.setText(String.valueOf(thanhTien));

    txtVAT4.setText(String.format("%.0f đ", vat));
    txtTamTinh4.setText(thanhTien + " đ");
    txtTongCong4.setText(String.format("%.0f đ", tongcong));
}

// ✅ Không cần sửa vì đúng rồi
public int layGiaPhong(String sophong) {
    List<Phong> listPhong = kn_csdl.findAll3(); // dùng findAll3
    for (Phong p : listPhong) {
        if (p.getSophong().equalsIgnoreCase(sophong)) {
            return p.getGiaphong();
        }
    }
    return 0;
}

// ✅ Sửa phần parse lại cho chắc chắn
public int layTienDienNuoc(String sophong, int thang, int nam) {
    List<Diennuoc> listDN = kn_csdl.findAll2(); // dùng findAll2
    for (Diennuoc dn : listDN) {
        if (dn.getSophong().equalsIgnoreCase(sophong)
                && dn.getThang() == thang
                && dn.getNam() == nam) {

            String raw = dn.getThanhtien();
            System.out.println("⚠️ Trước khi xử lý: " + raw); // in ra để kiểm tra

            raw = raw.replaceAll("[^\\d]", ""); // giữ lại số
            System.out.println("✅ Sau khi xử lý: " + raw);

            return Integer.parseInt(raw); // không còn dấu chấm hay đ nữa
        }
    }
    return 0;
}

    public void moDialogLoc() {
        JDialog dialog = new JDialog((Frame) null, "Lọc sinh viên", true);
        dialog.setSize(400, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(null); // căn giữa

        JCheckBox chkNam = new JCheckBox("Nam");
        JCheckBox chkNu = new JCheckBox("Nữ");

        JLabel lblGioiTinh = new JLabel("Giới tính:");
        JPanel panelGioiTinh = new JPanel();
        panelGioiTinh.add(chkNam);
        panelGioiTinh.add(chkNu);

        JLabel lblSoPhong = new JLabel("Số phòng:");
        JComboBox<String> cbbSoPhong = new JComboBox<>();
        // TODO: Load danh sách số phòng từ CSDL
        cbbSoPhong.addItem("Tất cả");
        cbbSoPhong.addItem("A101");
        cbbSoPhong.addItem("A102");
        cbbSoPhong.addItem("A103");
        cbbSoPhong.addItem("A104");
        cbbSoPhong.addItem("A105");
        cbbSoPhong.addItem("A201");
        cbbSoPhong.addItem("A202");
        cbbSoPhong.addItem("A203");
        cbbSoPhong.addItem("A204");
        cbbSoPhong.addItem("A205");
        cbbSoPhong.addItem("A301");
        cbbSoPhong.addItem("A302");
        cbbSoPhong.addItem("A303");
        cbbSoPhong.addItem("A304");
        cbbSoPhong.addItem("A305");
        cbbSoPhong.addItem("B101");
        cbbSoPhong.addItem("B102");
        cbbSoPhong.addItem("B103");
        cbbSoPhong.addItem("B104");
        cbbSoPhong.addItem("B105");
        cbbSoPhong.addItem("B201");
        cbbSoPhong.addItem("B202");
        cbbSoPhong.addItem("B203");
        cbbSoPhong.addItem("B204");
        cbbSoPhong.addItem("B205");
        cbbSoPhong.addItem("B301");
        cbbSoPhong.addItem("B302");
        cbbSoPhong.addItem("B303");
        cbbSoPhong.addItem("B304");
        cbbSoPhong.addItem("B305");
        cbbSoPhong.addItem("C101");
        cbbSoPhong.addItem("C102");
        cbbSoPhong.addItem("C103");
        cbbSoPhong.addItem("C104");
        cbbSoPhong.addItem("C105");
        cbbSoPhong.addItem("C201");
        cbbSoPhong.addItem("C202");
        cbbSoPhong.addItem("C203");
        cbbSoPhong.addItem("C204");
        cbbSoPhong.addItem("C205");
        cbbSoPhong.addItem("C301");
        cbbSoPhong.addItem("C302");
        cbbSoPhong.addItem("C303");
        cbbSoPhong.addItem("C304");
        cbbSoPhong.addItem("C305");

        JButton btnApDung = new JButton("Áp dụng");

        dialog.add(lblGioiTinh);
        dialog.add(panelGioiTinh);
        dialog.add(lblSoPhong);
        dialog.add(cbbSoPhong);
        dialog.add(new JLabel()); // ô trống
        dialog.add(btnApDung);

        btnApDung.addActionListener(e -> {
            boolean locNam = chkNam.isSelected();
            boolean locNu = chkNu.isSelected();
            String soPhong = cbbSoPhong.getSelectedItem().toString();

            // Gọi hàm lọc sinh viên
            locSinhVien(locNam, locNu, soPhong);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    public void locSinhVien(boolean locNam, boolean locNu, String soPhong) {
        DefaultTableModel model = (DefaultTableModel) tb_SinhVien.getModel();
        model.setRowCount(0); // clear bảng

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "")) {
            String sql = "SELECT * FROM students WHERE 1=1";

            if (locNam && !locNu) {
                sql += " AND gioi_tinh = 'Nam'";
            } else if (!locNam && locNu) {
                sql += " AND gioi_tinh = 'Nữ'";
            }

            if (!soPhong.equals("Tất cả")) {
                sql += " AND sophong = ?";
            }

            PreparedStatement stmt = conn.prepareStatement(sql);

            if (!soPhong.equals("Tất cả")) {
                stmt.setString(1, soPhong);
            }

            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()) {
                model.addRow(new Object[]{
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
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

//    private void hienThiThongTinHoaDon(String soPhong) {
//        try {
//            Connection conn2 =  (Connection) kn_csdl.findAll2();
//            Connection conn3 =  (Connection) kn_csdl.findAll3();
//
//        // Lấy tiền phòng từ tb_Phong
//        String sql1 = "SELECT giaphong FROM phong WHERE sophong = ?";
//            PreparedStatement pst1 = conn3.prepareStatement(sql1);
//            pst1.setString(1, soPhong);
//            ResultSet rs1 = pst1.executeQuery();
//
//            int tienPhong = 0;
//            if (rs1.next()) {
//                tienPhong = rs1.getInt("giaphong");
//                txtTienNha4.setText(formatVND(tienPhong));
//            }
//
//            // Lấy tiền điện nước từ bảng liên quan
//            String sql2 = "SELECT thanhtien FROM diennuoc WHERE sophong = ?";
//            PreparedStatement pst2 = conn2.prepareStatement(sql2);
//            pst2.setString(1, soPhong);
//            ResultSet rs2 = pst2.executeQuery();
//
//            int tongDienNuoc = 0;
//            if (rs2.next()) {
//                int diennuoc = rs2.getInt("thanhtien");
//                
//                tongDienNuoc = diennuoc+0;
//                txtTienDienNuoc4.setText(formatVND(tongDienNuoc));
//            }
//
//            // Thành tiền
//            int thanhTien = tienPhong + tongDienNuoc;
//            txtThanhTien4.setText(formatVND(thanhTien));
//
//            // Tổng cộng (có VAT 10%)
//            int tongCong = (int) (thanhTien * 1.1);
//            txtTongCong4.setText(formatVND(tongCong));
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    private void capNhatSoPhong() {
        String toa = (String) cbbToaNha2.getSelectedItem();
        String tang = (String) cbbTang2.getSelectedItem();

        if (toa == null || tang == null) {
            return;
        }

        cbbSoPhong2.removeAllItems();

        String key = toa + tang;

        for (String phong : allPhong) {
            if (phong.startsWith(key)) {
                cbbSoPhong2.addItem(phong);
            }
        }
    }

    private void capNhatSoPhong2() {
        String toa3 = (String) cbbToaNha3.getSelectedItem();
        String tang3 = (String) cbbTang3.getSelectedItem();

        if (toa3 == null || tang3 == null) {
            return;
        }

        cbbSoPhong3.removeAllItems();

        String key = toa3 + tang3;

        for (String phong : allPhong3) {
            if (phong.startsWith(key)) {
                cbbSoPhong3.addItem(phong);
            }
        }
    }

    private void capNhatSoPhong4() {
        String toa4 = (String) cbbToaNha4.getSelectedItem();
        String tang4 = (String) cbbTang4.getSelectedItem();

        if (toa4 == null || tang4 == null) {
            return;
        }

        cbbSoPhong4.removeAllItems();

        String key = toa4 + tang4;

        for (String phong : allPhong4) {
            if (phong.startsWith(key)) {
                cbbSoPhong4.addItem(phong);
            }
        }
    }

    private void capNhatTongTienPhong() {
        try {
            String tienDienStr = jLabel92.getText().replaceAll("[^\\d]", "");
            String tienNuocStr = jLabel98.getText().replaceAll("[^\\d]", "");

            int tienDien = Integer.parseInt(tienDienStr);
            int tienNuoc = Integer.parseInt(tienNuocStr);

            int tong = tienDien + tienNuoc;

            txtThanhTien2.setText(dinhDangVND(tong));
        } catch (Exception e) {
            txtThanhTien2.setText("0 đ");
        }
    }
    int width = 230;
    int height = 1035;

    void openMenubar() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < width; i++) {
                    try {
                        pnMenu.setSize(width, height);
                        Thread.sleep(2);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(GIAODIEN.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            }
        }).start();
    }

    void closeMenubar() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = width; i > 0; i--) {
                    pnMenu.setSize(i, height);

                }
            }
        }).start();
    }

    public void showSV() {
        DefaultTableModel model1 = (DefaultTableModel) tb_SinhVien.getModel();
        svList = kn_csdl.findAll();
        model1.setRowCount(0);
        for (SinhVien sv : svList) {
            model1.addRow(new Object[]{
                sv.getMasinhvien(),
                sv.getHoten(),
                sv.getEmail(),
                sv.getSdt(),
                sv.getNgaysinh(),
                sv.getGioitinh(),
                sv.getNamhoc(),
                sv.getDiachi(),
                sv.getNguoilienhe(),
                sv.getSdtnguoilienhe(),
                sv.getSophong()

            });
        }
    }

    public void showDienNuoc() {
        DefaultTableModel model2 = (DefaultTableModel) tb_DienNuoc.getModel();
        dnList = kn_csdl.findAll2();
        model2.setRowCount(0);
        for (Diennuoc sv : dnList) {
            model2.addRow(new Object[]{
                sv.getToanha(),
                sv.getTang(),
                sv.getSophong(),
                sv.getThang(),
                sv.getNam(),
                sv.getSodiencu(),
                sv.getSodienmoi(),
                sv.getSonuoccu(),
                sv.getSonuocmoi(),
                sv.getThanhtien()

            });
        }
    }

    public void showPhong() {
        DefaultTableModel model3 = (DefaultTableModel) tb_Phong.getModel();
        pList = kn_csdl.findAll3();
        model3.setRowCount(0);
        for (Phong p : pList) {
            model3.addRow(new Object[]{model3.getRowCount() + 1,
                p.getToanha(),
                p.getSophong(),
                p.getTang(),
                p.getTrangthai(),
                p.getSucchua(),
                p.getGiaphong(),
                p.getTiennghi()

            });
        }
    }

    public void showChuyenPhong() {
        DefaultTableModel model5 = (DefaultTableModel) tb_ChuyenPhong.getModel();
        cpList = kn_csdl.findAll5();
        model5.setRowCount(0);
        for (ChuyenPhong cp : cpList) {
            model5.addRow(new Object[]{
                cp.getMasinhvien(),
                cp.getHoten(),
                cp.getPhonghientai(),
                cp.getPhongmoi(),
                cp.getLoaiyeucau(),
                cp.getNgaythuchien(),
                cp.getTrangthai(),
                cp.getGhichu()

            });
        }
    }

    public void showSuCo() {
        DefaultTableModel model6 = (DefaultTableModel) tb_SuCo.getModel();
        scList = kn_csdl.findAll6();
        model6.setRowCount(0);
        for (SuCo sc : scList) {
            model6.addRow(new Object[]{
                sc.getMasinhvien(),
                sc.getHoten(),
                sc.getPhonghientai(),
                sc.getTrangthai(),
                sc.getLoaisuco(),
                sc.getNguoiphutrach(),
                sc.getTensuco(),
                sc.getMota()

            });
        }
    }

    public void showHoaDon() {
        DefaultTableModel model4 = (DefaultTableModel) tb_HoaDon.getModel();
        List<HoaDonn> hdList = kn_csdl.findAll4();  // Gọi hàm trả về danh sách hóa đơn
        model4.setRowCount(0);  // Xóa dữ liệu cũ trên bảng

        for (HoaDonn hd : hdList) {
            model4.addRow(new Object[]{
                hd.getMahoadon(),
                hd.getMaphong(),
                hd.getSophong(),
                hd.getMasv(),
                hd.getHoten(),
                hd.getThang(),
                hd.getNam(),
                hd.getTrangthai(),
                hd.getHanthanhtoan(),
                hd.getTiennha(),
                hd.getTiendiennuoc(),
                hd.getThanhtien()
            });
        }
    }

    public void loadTable() {
        DefaultTableModel model = (DefaultTableModel) tb_SinhVien.getModel();
        model.setRowCount(0);
        List<SinhVien> ds = kn_csdl.findAll(); // hoặc gọi lại danh sách SV từ DB

        for (SinhVien sv : ds) {
            model.addRow(new Object[]{
                sv.getMasinhvien(), sv.getHoten(), sv.getEmail(), sv.getSdt(),
                sv.getNgaysinh(), sv.getGioitinh(), sv.getNamhoc(), sv.getDiachi(),
                sv.getNguoilienhe(), sv.getSdtnguoilienhe(), sv.getSophong()
            });
        }
    }

    public void loadTable1() {
        DefaultTableModel mode3 = (DefaultTableModel) tb_Phong.getModel();
        mode3.setRowCount(0);
        List<Phong> ph = kn_csdl.findAll3(); // hoặc gọi lại danh sách SV từ DB

        for (Phong p : ph) {
            mode3.addRow(new Object[]{
                p.getMa_phong(),
                p.getToanha(),
                p.getSophong(),
                p.getTang(),
                p.getTrangthai(),
                p.getSucchua(),
                p.getGiaphong(),
                p.getTiennghi()
            });
            System.out.println("↪ " + p); // In để xác nhận DB đã update
        }
        System.out.println("→ loadTable1() được gọi");

    }

    public void loadTable3() {
        DefaultTableModel model5 = (DefaultTableModel) tb_ChuyenPhong.getModel();
        model5.setRowCount(0);
        List<ChuyenPhong> cpList = kn_csdl.findAll5(); // hoặc gọi lại danh sách SV từ DB

        for (ChuyenPhong cp : cpList) {
            model5.addRow(new Object[]{
                cp.getMasinhvien(),
                cp.getHoten(),
                cp.getPhonghientai(),
                cp.getPhongmoi(),
                cp.getLoaiyeucau(),
                cp.getNgaythuchien(),
                cp.getTrangthai(),
                cp.getGhichu()

            });
        }
        System.out.println("→ loadTable1() được gọi");

    }

    public void loadTable4() {
        DefaultTableModel model6 = (DefaultTableModel) tb_SuCo.getModel();
        model6.setRowCount(0);
        List<SuCo> scList = kn_csdl.findAll6(); // hoặc gọi lại danh sách SV từ DB

        for (SuCo sc : scList) {
            model6.addRow(new Object[]{
                sc.getMasinhvien(),
                sc.getHoten(),
                sc.getPhonghientai(),
                sc.getTrangthai(),
                sc.getLoaisuco(),
                sc.getNguoiphutrach(),
                sc.getTensuco(),
                sc.getMota()

            });
        }
        System.out.println("→ loadTable1() được gọi");

    }

    public void loadTableYeuCau2() {
        DefaultTableModel model = (DefaultTableModel) tb_ChuyenPhong.getModel();
        model.setRowCount(0);

        List<ChuyenPhong> cpList = kn_csdl.findAll5(); // hoặc tên hàm load dữ liệu của bạn

        for (ChuyenPhong yc : cpList) {
            model.addRow(new Object[]{
                yc.getMasinhvien(),
                yc.getHoten(),
                yc.getPhonghientai(),
                yc.getPhongmoi(),
                yc.getLoaiyeucau(),
                yc.getNgaythuchien(),
                yc.getTrangthai(),
                yc.getGhichu()
            });
        }
    }

    public void loadTableSuCo3() {
        DefaultTableModel model6 = (DefaultTableModel) tb_SuCo.getModel();
        model6.setRowCount(0); // clear table

        List<SuCo> scList = kn_csdl.findAll6(); // lấy từ DB
        for (SuCo sc : scList) {
            model6.addRow(new Object[]{
                sc.getMasinhvien(),
                sc.getHoten(),
                sc.getPhonghientai(),
                sc.getLoaisuco(),
                sc.getTrangthai(),
                sc.getNguoiphutrach(),
                sc.getTensuco(),
                sc.getMota()
            });
        }
    }

    private void capNhatSoLieuThongKe() {
        int tongPhong = 0;
        int phongTrong = 0;
        int daThue = 0;

        DefaultTableModel model = (DefaultTableModel) tb_Phong.getModel();
        tongPhong = model.getRowCount();

        for (int i = 0; i < tongPhong; i++) {
            String trangThai = model.getValueAt(i, 4).toString().trim().toLowerCase();

            // Kiểm tra có dấu đầy đủ
            if (trangThai.contains("còn trống")) {
                phongTrong++;
            } else if (trangThai.contains("có người ở")) {
                daThue++;
            }
        }

        // Gán lại số vào các JLabel trong JPanel
        lblTongPhongg.setText(String.valueOf(tongPhong));
        lblPhongTrongg.setText(String.valueOf(phongTrong));
        lblDaThuee.setText(String.valueOf(daThue));
    }

    private void capNhatSoLieuChuyenPhong2() {
        int choDuyet = 0;
        int daDuyet = 0;
        int hoanThanh = 0;
        int tongYeuCau = 0;

        DefaultTableModel mode5 = (DefaultTableModel) tb_ChuyenPhong.getModel();
        tongYeuCau = mode5.getRowCount();

        for (int i = 0; i < tongYeuCau; i++) {
            String trangThai = mode5.getValueAt(i, 6).toString().trim().toLowerCase(); // cột 6 là Trạng thái

            if (trangThai.equals("chờ duyệt")) {
                choDuyet++;
            } else if (trangThai.equals("đã duyệt")) {
                daDuyet++;
            } else if (trangThai.equals("hoàn thành")) {
                hoanThanh++;
            }
        }

        // Gán số liệu vào JLabel (hoặc JTextField hiển thị tương ứng)
        lblChoDuyet.setText(String.valueOf(choDuyet));
        lblDaDuyet.setText(String.valueOf(daDuyet));
        lblHoanThanh.setText(String.valueOf(hoanThanh));
        lblTongYeuCau.setText(String.valueOf(tongYeuCau));
    }

    public void updateDashboardLabels() {
        Connection connection = null;
        PreparedStatement ps;
        ResultSet rs;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");

            // Tổng doanh thu
            ps = connection.prepareStatement("SELECT SUM(thanhtien) AS total_revenue FROM taohoadon WHERE trangthai = 'Đã thanh toán'");
            rs = ps.executeQuery();
            if (rs.next()) {
                double totalRevenue = rs.getDouble("total_revenue");
                DecimalFormat df = new DecimalFormat("#,###");
                lblTongDoanhThu.setText(df.format(totalRevenue) + " đ");
            }

            // Hóa đơn chờ thanh toán
            ps = connection.prepareStatement("SELECT COUNT(*) AS count_waiting FROM taohoadon WHERE trangthai = 'Chờ thanh toán'");
            rs = ps.executeQuery();
            if (rs.next()) {
                int countWaiting = rs.getInt("count_waiting");
                lblChoThanhToan.setText(String.valueOf(countWaiting)); // JLabel cho chờ thanh toán
            }

            // Hóa đơn đã thanh toán
            ps = connection.prepareStatement("SELECT COUNT(*) AS count_paid FROM taohoadon WHERE trangthai = 'Đã thanh toán'");
            rs = ps.executeQuery();
            if (rs.next()) {
                int countPaid = rs.getInt("count_paid");
                lblDaThanhToan.setText(String.valueOf(countPaid)); // JLabel cho đã thanh toán
            }

            // Tổng số hóa đơn
            ps = connection.prepareStatement("SELECT COUNT(*) AS count_all FROM taohoadon");
            rs = ps.executeQuery();
            if (rs.next()) {
                int countAll = rs.getInt("count_all");
                lblTongHoaDon.setText(String.valueOf(countAll)); // JLabel tổng hóa đơn
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateDashboardLabels2() {
        Connection connection = null;
        PreparedStatement ps;
        ResultSet rs;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");

            // Tổng doanh thu
            ps = connection.prepareStatement("SELECT SUM(thanhtien) AS total_revenue FROM taohoadon WHERE trangthai = 'Đã thanh toán'");
            rs = ps.executeQuery();
            if (rs.next()) {
                float totalRevenue = (float) rs.getDouble("total_revenue");
                DecimalFormat df = new DecimalFormat("#,###");
                lblTongDoanhThu1.setText(df.format(totalRevenue) + " đ");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateDashboardLabels3() {
        Connection connection = null;
        PreparedStatement ps;
        ResultSet rs;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");

            // Hóa đơn chờ thanh toán
            ps = connection.prepareStatement("SELECT COUNT(*) AS count_waiting FROM taohoadon WHERE trangthai = 'Chờ thanh toán'");
            rs = ps.executeQuery();
            if (rs.next()) {
                int countWaiting = rs.getInt("count_waiting");
                lblChoThanhToan1.setText(String.valueOf(countWaiting)); // JLabel cho chờ thanh toán
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateTyLeLapDay() {
        Connection connection = null;
        PreparedStatement ps;
        ResultSet rs;

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlkytucxa2", "root", "");

            // Tổng số phòng
            ps = connection.prepareStatement("SELECT COUNT(*) AS total FROM phong");
            rs = ps.executeQuery();
            int total = 0;
            if (rs.next()) {
                total = rs.getInt("total");
            }

            // Số phòng có người
            ps = connection.prepareStatement("SELECT COUNT(*) AS filled FROM phong WHERE trangthai = 'Có người ở'");
            rs = ps.executeQuery();
            int filled = 0;
            if (rs.next()) {
                filled = rs.getInt("filled");
            }

            // Tính tỷ lệ phần trăm
            double tyLe = 0;
            if (total > 0) {
                tyLe = ((double) filled / total) * 100;
            }

            // Định dạng và hiển thị
            DecimalFormat df = new DecimalFormat("#0.00");
            lblTyLeLapDay.setText(df.format(tyLe) + " %");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void exportToCSV(JTable table, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            TableModel model = table.getModel();
            String lineSeparator = System.lineSeparator();
            String delimiter = ";"; // ✅ Dùng ; để Excel hiểu đúng cột

            // Ghi tên cột
            for (int i = 0; i < model.getColumnCount(); i++) {
                bw.write("\"" + model.getColumnName(i) + "\"");
                if (i < model.getColumnCount() - 1) {
                    bw.write(delimiter);
                }
            }
            bw.write(lineSeparator);

            // Ghi dữ liệu
            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    Object value = model.getValueAt(i, j);
                    String text = value != null ? value.toString() : "";
                    text = text.replace("\"", "\"\"");
                    bw.write("\"" + text + "\"");
                    if (j < model.getColumnCount() - 1) {
                        bw.write(delimiter);
                    }
                }
                bw.write(lineSeparator);
            }

            bw.flush();
            JOptionPane.showMessageDialog(this, "Xuất file thành công!");

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(new File(filePath));
            }

        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xuất file!");
        }
    }
    
    private PdfPCell getCell(String content, com.itextpdf.text.Font font) {
    PdfPCell cell = new PdfPCell(new Phrase(content, font));
    cell.setBorder(PdfPCell.NO_BORDER); // Loại bỏ viền nếu cần
    return cell;
}

private Paragraph getRightAligned(String content, com.itextpdf.text.Font font) {
    Paragraph p = new Paragraph(content, font);
    p.setAlignment(Element.ALIGN_RIGHT);
    return p;
}
    
    private int tinhTienDien(int soDien) {
    int tien = 0;
    if (soDien <= 100) {
        tien = soDien * 2000;
    } else if (soDien <= 200) {
        tien = 100 * 2000 + (soDien - 100) * 2500;
    } else if (soDien <= 300) {
        tien = 100 * 2000 + 100 * 2500 + (soDien - 200) * 3000;
    } else if (soDien <= 400) {
        tien = 100 * 2000 + 100 * 2500 + 100 * 3000 + (soDien - 300) * 3500;
    } else {
        tien = 100 * 2000 + 100 * 2500 + 100 * 3000 + 100 * 3500 + (soDien - 400) * 4000;
    }
    return tien;
}
    
        
    private void layThongTinChiTiet(String hoTen) {
    String url = "jdbc:mysql://localhost:3306/qlkytucxa2";
    String user = "root";
    String password = "";

    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement stmt = conn.prepareStatement("SELECT ma_sv, ho_ten, ma_phong FROM students WHERE ho_ten = ?")) {

        stmt.setString(1, hoTen);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String masv = rs.getString("ma_sv");
            String maphong = rs.getString("ma_phong");
            txtMaSV4.setText(masv);
            txtMaPhong4.setText(maphong);
            // Cập nhật các trường khác bằng cách gọi xuLyChonPhongThangNam với dữ liệu đã có
            xuLyChonPhongThangNam(); // Chỉ gọi khi cần
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Lỗi truy vấn CSDL: " + ex.getMessage());
    }
}

    // Seed dữ liệu ban đầu cho tầng
    private String dinhDangVND(int soTien) {
        Locale localeVN = new Locale("vi", "VN");
        NumberFormat format = NumberFormat.getInstance(localeVN);
        return format.format(soTien) + " đ";
    }

    private String formatVND(int value) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(value) + " đ";
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel10 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        pnMenu = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jButton9 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton28 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jToggleButton2 = new javax.swing.JToggleButton();
        jToggleButton6 = new javax.swing.JToggleButton();
        jToggleButton7 = new javax.swing.JToggleButton();
        jToggleButton4 = new javax.swing.JToggleButton();
        jToggleButton8 = new javax.swing.JToggleButton();
        jToggleButton9 = new javax.swing.JToggleButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        home = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        quanlyphong = new javax.swing.JPanel();
        jPanel52 = new javax.swing.JPanel();
        jLabel185 = new javax.swing.JLabel();
        lblPhongTrong = new javax.swing.JPanel();
        lblPhongTrongg = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jLabel189 = new javax.swing.JLabel();
        lblDaThue = new javax.swing.JPanel();
        lblDaThuee = new javax.swing.JLabel();
        jPanel48 = new javax.swing.JPanel();
        jLabel186 = new javax.swing.JLabel();
        jPanel57 = new javax.swing.JPanel();
        txtTimKiemPhong = new javax.swing.JTextField();
        jButton11 = new javax.swing.JButton();
        jLabel187 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tb_Phong = new javax.swing.JTable();
        lblTongPhong = new javax.swing.JPanel();
        lblTongPhongg = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel188 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        btnLox = new javax.swing.JButton();
        jLabel155 = new javax.swing.JLabel();
        quanlysinhvien = new javax.swing.JPanel();
        jPanel58 = new javax.swing.JPanel();
        txtTimKiem1 = new javax.swing.JTextField();
        jLabel192 = new javax.swing.JLabel();
        jToggleButton11 = new javax.swing.JToggleButton();
        jButton27 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        tb_SinhVien = new javax.swing.JTable();
        jLabel191 = new javax.swing.JLabel();
        jPanel49 = new javax.swing.JPanel();
        jButton21 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jLabel65 = new javax.swing.JLabel();
        quanlycongto = new javax.swing.JPanel();
        jPanel59 = new javax.swing.JPanel();
        jLabel193 = new javax.swing.JLabel();
        jPanel64 = new javax.swing.JPanel();
        txtTimKiemDN = new javax.swing.JTextField();
        jButton14 = new javax.swing.JButton();
        jLabel198 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jScrollPane6 = new javax.swing.JScrollPane();
        tb_DienNuoc = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton22 = new javax.swing.JButton();
        jLabel199 = new javax.swing.JLabel();
        hoadon = new javax.swing.JPanel();
        jPanel65 = new javax.swing.JPanel();
        jLabel200 = new javax.swing.JLabel();
        jPanel66 = new javax.swing.JPanel();
        lblChoThanhToan = new javax.swing.JLabel();
        jPanel54 = new javax.swing.JPanel();
        jLabel206 = new javax.swing.JLabel();
        jPanel67 = new javax.swing.JPanel();
        lblTongDoanhThu = new javax.swing.JLabel();
        jPanel53 = new javax.swing.JPanel();
        jLabel202 = new javax.swing.JLabel();
        jPanel68 = new javax.swing.JPanel();
        lblTongHoaDon = new javax.swing.JLabel();
        jPanel56 = new javax.swing.JPanel();
        jLabel212 = new javax.swing.JLabel();
        jPanel69 = new javax.swing.JPanel();
        lblDaThanhToan = new javax.swing.JLabel();
        jPanel55 = new javax.swing.JPanel();
        jLabel208 = new javax.swing.JLabel();
        jPanel70 = new javax.swing.JPanel();
        txtTimKiemHD = new javax.swing.JTextField();
        jButton16 = new javax.swing.JButton();
        jLabel205 = new javax.swing.JLabel();
        jButton25 = new javax.swing.JButton();
        jButton29 = new javax.swing.JButton();
        jScrollPane7 = new javax.swing.JScrollPane();
        tb_HoaDon = new javax.swing.JTable();
        jButton24 = new javax.swing.JButton();
        jButton26 = new javax.swing.JButton();
        jButton30 = new javax.swing.JButton();
        thongke = new javax.swing.JPanel();
        jPanel50 = new javax.swing.JPanel();
        jPanel51 = new javax.swing.JPanel();
        jPanel71 = new javax.swing.JPanel();
        lblTongHoaDon1 = new javax.swing.JLabel();
        jPanel72 = new javax.swing.JPanel();
        jLabel215 = new javax.swing.JLabel();
        jPanel73 = new javax.swing.JPanel();
        lblChoThanhToan1 = new javax.swing.JLabel();
        jPanel62 = new javax.swing.JPanel();
        jLabel213 = new javax.swing.JLabel();
        jPanel74 = new javax.swing.JPanel();
        lblTongDoanhThu1 = new javax.swing.JLabel();
        jPanel61 = new javax.swing.JPanel();
        jLabel210 = new javax.swing.JLabel();
        jPanel75 = new javax.swing.JPanel();
        lblTyLeLapDay = new javax.swing.JLabel();
        jPanel63 = new javax.swing.JPanel();
        jLabel214 = new javax.swing.JLabel();
        jPanel60 = new javax.swing.JPanel();
        jLabel216 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        TaiKhoan = new javax.swing.JPanel();
        sinhvien = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jPanel21 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        txtHoTen = new javax.swing.JTextField();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        txtNgaySinh = new javax.swing.JTextField();
        jLabel57 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        cbbGioiTinh = new javax.swing.JComboBox<>();
        jLabel60 = new javax.swing.JLabel();
        txtNamHoc = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        txtNguoiLH = new javax.swing.JTextField();
        jLabel64 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        txtSDTNLH = new javax.swing.JTextField();
        jLabel59 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        cbbSoPhong = new javax.swing.JComboBox<>();
        jLabel61 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        chisodien1 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel42 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        jLabel66 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        btnThemDienNuoc = new javax.swing.JButton();
        jToggleButton1 = new javax.swing.JToggleButton();
        jTextField21 = new javax.swing.JTextField();
        cbbToaNha2 = new javax.swing.JComboBox<>();
        jLabel82 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        jLabel70 = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        jLabel84 = new javax.swing.JLabel();
        jLabel85 = new javax.swing.JLabel();
        cbbThang2 = new javax.swing.JComboBox<>();
        cbbNam2 = new javax.swing.JComboBox<>();
        jPanel28 = new javax.swing.JPanel();
        jLabel71 = new javax.swing.JLabel();
        txtSoDienMoi2 = new javax.swing.JTextField();
        txtSoDienCu2 = new javax.swing.JTextField();
        jLabel88 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jLabel86 = new javax.swing.JLabel();
        jLabel87 = new javax.swing.JLabel();
        jLabel90 = new javax.swing.JLabel();
        jLabel91 = new javax.swing.JLabel();
        jLabel92 = new javax.swing.JLabel();
        jLabel89 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        jLabel73 = new javax.swing.JLabel();
        txtSoNuocMoi2 = new javax.swing.JTextField();
        txtSoNuocCu2 = new javax.swing.JTextField();
        jPanel32 = new javax.swing.JPanel();
        jLabel94 = new javax.swing.JLabel();
        jLabel95 = new javax.swing.JLabel();
        jLabel96 = new javax.swing.JLabel();
        jLabel97 = new javax.swing.JLabel();
        jLabel98 = new javax.swing.JLabel();
        jLabel100 = new javax.swing.JLabel();
        jLabel101 = new javax.swing.JLabel();
        jPanel30 = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        txtThanhTien2 = new javax.swing.JLabel();
        cbbSoPhong2 = new javax.swing.JComboBox<>();
        jLabel83 = new javax.swing.JLabel();
        cbbTang2 = new javax.swing.JComboBox<>();
        jLabel58 = new javax.swing.JLabel();
        capnhatthongtinphong = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        jPanel33 = new javax.swing.JPanel();
        jPanel34 = new javax.swing.JPanel();
        jLabel76 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        btnThemPhong = new javax.swing.JButton();
        jToggleButton5 = new javax.swing.JToggleButton();
        jLabel102 = new javax.swing.JLabel();
        jTextField22 = new javax.swing.JTextField();
        jLabel103 = new javax.swing.JLabel();
        cbbTrangThai3 = new javax.swing.JComboBox<>();
        jLabel128 = new javax.swing.JLabel();
        txtGiaPhong3 = new javax.swing.JTextField();
        jLabel161 = new javax.swing.JLabel();
        jLabel162 = new javax.swing.JLabel();
        cbbTang3 = new javax.swing.JComboBox<>();
        jLabel104 = new javax.swing.JLabel();
        cbbToaNha3 = new javax.swing.JComboBox<>();
        txtSucChua3 = new javax.swing.JTextField();
        chbTuLanh = new javax.swing.JCheckBox();
        chbBanHoc = new javax.swing.JCheckBox();
        chbWifi = new javax.swing.JCheckBox();
        chbDieuHoa = new javax.swing.JCheckBox();
        jLabel164 = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        jLabel106 = new javax.swing.JLabel();
        jLabel107 = new javax.swing.JLabel();
        jLabel108 = new javax.swing.JLabel();
        cbbSoPhong3 = new javax.swing.JComboBox<>();
        jLabel160 = new javax.swing.JLabel();
        taohoadon = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jPanel35 = new javax.swing.JPanel();
        jPanel36 = new javax.swing.JPanel();
        jLabel109 = new javax.swing.JLabel();
        jLabel110 = new javax.swing.JLabel();
        jLabel111 = new javax.swing.JLabel();
        jToggleButton10 = new javax.swing.JToggleButton();
        mauhd = new javax.swing.JPanel();
        btnXemTruoc1 = new javax.swing.JButton();
        jLabel112 = new javax.swing.JLabel();
        jTextField23 = new javax.swing.JTextField();
        jLabel113 = new javax.swing.JLabel();
        cbbThang4 = new javax.swing.JComboBox<>();
        jLabel129 = new javax.swing.JLabel();
        cbbHanThanhToan4 = new javax.swing.JComboBox<>();
        jLabel166 = new javax.swing.JLabel();
        cbbNam4 = new javax.swing.JComboBox<>();
        jLabel115 = new javax.swing.JLabel();
        txtThanhTien4 = new javax.swing.JTextField();
        cbbTrangThai4 = new javax.swing.JComboBox<>();
        jLabel130 = new javax.swing.JLabel();
        jLabel132 = new javax.swing.JLabel();
        txtTienNha4 = new javax.swing.JTextField();
        jLabel133 = new javax.swing.JLabel();
        txtTienDienNuoc4 = new javax.swing.JTextField();
        jLabel116 = new javax.swing.JLabel();
        jLabel118 = new javax.swing.JLabel();
        jLabel119 = new javax.swing.JLabel();
        txtTongCong4 = new javax.swing.JLabel();
        txtTamTinh4 = new javax.swing.JLabel();
        jLabel122 = new javax.swing.JLabel();
        txtVAT4 = new javax.swing.JLabel();
        cbbTang4 = new javax.swing.JComboBox<>();
        jLabel163 = new javax.swing.JLabel();
        cbbToaNha4 = new javax.swing.JComboBox<>();
        jLabel156 = new javax.swing.JLabel();
        cbbSoPhong4 = new javax.swing.JComboBox<>();
        jLabel105 = new javax.swing.JLabel();
        btnXemTruoc = new javax.swing.JButton();
        txtMaSV4 = new javax.swing.JTextField();
        jLabel134 = new javax.swing.JLabel();
        jLabel157 = new javax.swing.JLabel();
        txtMaPhong4 = new javax.swing.JTextField();
        jLabel158 = new javax.swing.JLabel();
        cbbHoTen4 = new javax.swing.JComboBox<>();
        jLabel169 = new javax.swing.JLabel();
        chuyenphong = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel126 = new javax.swing.JLabel();
        jPanel37 = new javax.swing.JPanel();
        jLabel135 = new javax.swing.JLabel();
        lblChoDuyet = new javax.swing.JLabel();
        jPanel38 = new javax.swing.JPanel();
        jLabel136 = new javax.swing.JLabel();
        lblDaDuyet = new javax.swing.JLabel();
        jPanel39 = new javax.swing.JPanel();
        jLabel127 = new javax.swing.JLabel();
        lblHoanThanh = new javax.swing.JLabel();
        jPanel40 = new javax.swing.JPanel();
        jLabel137 = new javax.swing.JLabel();
        lblTongYeuCau = new javax.swing.JLabel();
        jPanel41 = new javax.swing.JPanel();
        txtTimKiem5 = new javax.swing.JTextField();
        jLabel138 = new javax.swing.JLabel();
        jButton18 = new javax.swing.JButton();
        jButton20 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jLabel44 = new javax.swing.JLabel();
        baocao = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tb_ChuyenPhong = new javax.swing.JTable();
        jButton23 = new javax.swing.JButton();
        btnLoc = new javax.swing.JButton();
        jLabel170 = new javax.swing.JLabel();
        Baocaosuco = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        jLabel143 = new javax.swing.JLabel();
        jPanel43 = new javax.swing.JPanel();
        jLabel144 = new javax.swing.JLabel();
        lblChoXuLy = new javax.swing.JLabel();
        jPanel44 = new javax.swing.JPanel();
        jLabel146 = new javax.swing.JLabel();
        lblDangXuLy = new javax.swing.JLabel();
        jPanel45 = new javax.swing.JPanel();
        jLabel148 = new javax.swing.JLabel();
        lblHoanThanh2 = new javax.swing.JLabel();
        jPanel46 = new javax.swing.JPanel();
        jLabel150 = new javax.swing.JLabel();
        lblKhanCap = new javax.swing.JLabel();
        jPanel47 = new javax.swing.JPanel();
        txtTimKiem6 = new javax.swing.JTextField();
        jLabel152 = new javax.swing.JLabel();
        btnTimKiem = new javax.swing.JButton();
        Xóa = new javax.swing.JButton();
        jButton19 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tb_SuCo = new javax.swing.JTable();
        jLabel153 = new javax.swing.JLabel();
        baocao1 = new javax.swing.JPanel();
        btnLoc2 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel171 = new javax.swing.JLabel();

        jCheckBox1.setText("jCheckBox1");

        jLabel10.setText("jLabel10");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jLabel4.setText("jLabel4");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "THÔNG TIN SINH VIÊN", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(102, 204, 255))); // NOI18N

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 680, Short.MAX_VALUE)
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );

        jPanel23.setBackground(new java.awt.Color(255, 255, 255));
        jPanel23.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "THÔNG TIN SINH VIÊN", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(102, 204, 255))); // NOI18N

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 680, Short.MAX_VALUE)
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 398, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel2.setPreferredSize(new java.awt.Dimension(1525, 872));

        jPanel3.setBackground(new java.awt.Color(102, 204, 255));
        jPanel3.setForeground(new java.awt.Color(153, 204, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(1525, 872));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8_menu_48px_1.png"))); // NOI18N
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });

        pnMenu.setBackground(new java.awt.Color(102, 204, 255));
        pnMenu.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnMenu.setPreferredSize(new java.awt.Dimension(300, 900));
        pnMenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 102));
        jLabel16.setText("KÝ TÚC XÁ ");
        pnMenu.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 110, -1, -1));

        jPanel6.setBackground(new java.awt.Color(51, 204, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(200, 211));

        jButton9.setBackground(new java.awt.Color(102, 204, 255));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Đăng Xuất");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(102, 204, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Báo Lỗi");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton28.setBackground(new java.awt.Color(102, 204, 255));
        jButton28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton28.setForeground(new java.awt.Color(255, 255, 255));
        jButton28.setText("Giới thiệu");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton28, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(105, Short.MAX_VALUE))
        );

        pnMenu.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 280, 280));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-close-16.png"))); // NOI18N
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        pnMenu.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 20, 20));

        jLabel1.setBackground(new java.awt.Color(204, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/Screenshot 2025-07-02 124817.png"))); // NOI18N
        pnMenu.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 0, 290, 130));

        jLabel14.setText("jLabel2");
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
        });
        pnMenu.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(167, 6, 30, 20));

        jToggleButton2.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton2.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-electric-meter-48.png"))); // NOI18N
        jToggleButton2.setText("Quản Lý Công Tơ");
        jToggleButton2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton2ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 350, 260, 80));

        jToggleButton6.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton6.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-billing-machine-48.png"))); // NOI18N
        jToggleButton6.setText("Hóa Đơn");
        jToggleButton6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton6ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-110, 430, 360, 70));

        jToggleButton7.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton7.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-positive-dynamic-48.png"))); // NOI18N
        jToggleButton7.setText("Thống Kê");
        jToggleButton7.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton7ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-140, 500, 430, 70));

        jToggleButton4.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton4.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-home-48.png"))); // NOI18N
        jToggleButton4.setText(" Trang Chủ");
        jToggleButton4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton4ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-80, 130, 330, 80));

        jToggleButton8.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton8.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-room-48.png"))); // NOI18N
        jToggleButton8.setText("Quản Lý Phòng");
        jToggleButton8.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton8ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-50, 210, 290, 70));

        jToggleButton9.setBackground(new java.awt.Color(102, 204, 255));
        jToggleButton9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jToggleButton9.setForeground(new java.awt.Color(255, 255, 255));
        jToggleButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-student-48.png"))); // NOI18N
        jToggleButton9.setText("Quản Lý Sinh Viên");
        jToggleButton9.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jToggleButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton9ActionPerformed(evt);
            }
        });
        pnMenu.add(jToggleButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 280, 280, 70));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2019, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 955, Short.MAX_VALUE)
        );

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/male_user_50px.png"))); // NOI18N
        jLabel15.setText(" Xin Chào Admin");

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/group_message_26px.png"))); // NOI18N
        jLabel17.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel17MouseClicked(evt);
            }
        });

        jPanel5.setLayout(new java.awt.CardLayout());

        home.setBackground(new java.awt.Color(153, 153, 255));
        home.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel12.setForeground(new java.awt.Color(0, 204, 255));
        jPanel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel12MouseClicked(evt);
            }
        });
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-add-user-96.png"))); // NOI18N
        jPanel12.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 50, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 204, 255));
        jLabel7.setText("Tiếp nhận đăng ký thông tin cho sinh viên");
        jPanel12.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 230, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 204, 255));
        jLabel8.setText("_______________________________________________");
        jPanel12.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 200, 390, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 204, 255));
        jLabel9.setText("ĐĂNG KÝ THÔNG TIN SINH VIÊN");
        jPanel12.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, -1));

        home.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 380, 270));

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel14.setForeground(new java.awt.Color(0, 204, 255));
        jPanel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel14MouseClicked(evt);
            }
        });

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-room-96 (1).png"))); // NOI18N

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(0, 204, 255));
        jLabel23.setText("Cập nhật sửa và thêm thông tin các phòng ký túc");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(102, 204, 255));
        jLabel24.setText("____________________________________________");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(0, 204, 255));
        jLabel25.setText("Cập nhật thông tin phòng  ");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addComponent(jLabel22)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel25)
                        .addGap(54, 54, 54))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addContainerGap())))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel22)
                .addGap(18, 18, 18)
                .addComponent(jLabel25)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel24)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel23)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        home.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 80, 360, 270));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel13.setForeground(new java.awt.Color(0, 204, 255));
        jPanel13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel13MouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel13MouseExited(evt);
            }
        });
        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(0, 204, 255));
        jLabel19.setText("Thông kê điện nước và cập nhật theo từng tháng");
        jPanel13.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 204, 255));
        jLabel20.setText("_______________________________________________");
        jPanel13.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 200, 380, -1));

        jLabel21.setBackground(new java.awt.Color(255, 255, 255));
        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(0, 204, 255));
        jLabel21.setText("CẬP NHẬT CHỈ SỐ ĐIỆN NƯỚC");
        jPanel13.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-add-96 (1).png"))); // NOI18N
        jPanel13.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 50, -1, -1));

        home.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 80, 380, 270));

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel15.setForeground(new java.awt.Color(0, 204, 255));
        jPanel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel15MouseClicked(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(0, 204, 255));
        jLabel27.setText("Lập hóa đơn tiền phòng cho từng phòng");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(102, 204, 255));
        jLabel28.setText("______________________________________________");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(0, 204, 255));
        jLabel29.setText("Tạo hóa đơn thanh toán");

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-add-properties-96.png"))); // NOI18N

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel18)
                .addGap(147, 147, 147))
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addComponent(jLabel29)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel27)
                        .addGap(54, 54, 54))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel18)
                .addGap(12, 12, 12)
                .addComponent(jLabel29)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel28)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel27)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        home.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, 380, 270));

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel19.setForeground(new java.awt.Color(0, 204, 255));
        jPanel19.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel19MouseClicked(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(0, 204, 255));
        jLabel30.setText("Quản lý và cập nhận thông tin sinh viên");

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(102, 204, 255));
        jLabel31.setText("______________________________________________");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(0, 204, 255));
        jLabel32.setText("Chuyển – trả phòng  ");

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-denied-96.png"))); // NOI18N

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(0, 204, 255));
        jLabel34.setText(" chuyển trả phòng");

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                        .addComponent(jLabel32)
                        .addGap(89, 89, 89))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                        .addComponent(jLabel30)
                        .addGap(50, 50, 50))))
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(jLabel33))
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addGap(119, 119, 119)
                        .addComponent(jLabel34))
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jLabel33)
                .addGap(14, 14, 14)
                .addComponent(jLabel32)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel31)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel30)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel34)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        home.add(jPanel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 420, 370, 270));

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255), new java.awt.Color(102, 204, 255)));
        jPanel20.setForeground(new java.awt.Color(0, 204, 255));
        jPanel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel20MouseClicked(evt);
            }
        });

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(0, 204, 255));
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel35.setText("Xử lý trường hợp hỏng hóc thiết bị điện nước ");

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(102, 204, 255));
        jLabel36.setText("______________________________________________");

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(0, 204, 255));
        jLabel37.setText("Báo hỏng – xử lý sự cố");

        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-repair-96.png"))); // NOI18N

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(0, 204, 255));
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel39.setText("            hoặc vi phạm sử dụng sai quy định.");

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel20Layout.createSequentialGroup()
                            .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addContainerGap())
                        .addGroup(jPanel20Layout.createSequentialGroup()
                            .addGap(58, 58, 58)
                            .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                                    .addComponent(jLabel37)
                                    .addGap(82, 82, 82))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                                    .addComponent(jLabel38)
                                    .addGap(133, 133, 133)))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                        .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel38)
                .addGap(18, 18, 18)
                .addComponent(jLabel37)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel36)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel35)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel39)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        home.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 420, 370, 280));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        jLabel5.setPreferredSize(new java.awt.Dimension(1525, 872));
        home.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-50, 0, 1857, 870));

        jPanel5.add(home, "card2");

        quanlyphong.setBackground(new java.awt.Color(153, 255, 153));
        quanlyphong.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel52.setBackground(new java.awt.Color(51, 102, 255));

        jLabel185.setBackground(new java.awt.Color(255, 255, 255));
        jLabel185.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel185.setForeground(new java.awt.Color(255, 255, 255));
        jLabel185.setText("QUẢN LÝ PHÒNG KÝ TÚC");

        javax.swing.GroupLayout jPanel52Layout = new javax.swing.GroupLayout(jPanel52);
        jPanel52.setLayout(jPanel52Layout);
        jPanel52Layout.setHorizontalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel52Layout.createSequentialGroup()
                .addGap(626, 626, 626)
                .addComponent(jLabel185, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(690, Short.MAX_VALUE))
        );
        jPanel52Layout.setVerticalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel52Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel185)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        quanlyphong.add(jPanel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        lblPhongTrong.setBackground(new java.awt.Color(102, 204, 255));
        lblPhongTrong.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPhongTrongg.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblPhongTrongg.setForeground(new java.awt.Color(255, 255, 255));
        lblPhongTrongg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPhongTrongg.setText("jLabel13");
        lblPhongTrong.add(lblPhongTrongg, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 60, 70, 30));

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));

        jLabel189.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel189.setText("Phòng trống");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addContainerGap(66, Short.MAX_VALUE)
                .addComponent(jLabel189, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
                .addGap(0, 5, Short.MAX_VALUE)
                .addComponent(jLabel189))
        );

        lblPhongTrong.add(jPanel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 30));

        quanlyphong.add(lblPhongTrong, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 100, 240, 110));

        lblDaThue.setBackground(new java.awt.Color(102, 204, 255));

        lblDaThuee.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblDaThuee.setForeground(new java.awt.Color(255, 255, 255));
        lblDaThuee.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDaThuee.setText("jLabel74");

        jPanel48.setBackground(new java.awt.Color(255, 255, 255));

        jLabel186.setBackground(new java.awt.Color(255, 255, 255));
        jLabel186.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel186.setText("Đã thuê");

        javax.swing.GroupLayout jPanel48Layout = new javax.swing.GroupLayout(jPanel48);
        jPanel48.setLayout(jPanel48Layout);
        jPanel48Layout.setHorizontalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel48Layout.createSequentialGroup()
                .addContainerGap(82, Short.MAX_VALUE)
                .addComponent(jLabel186, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
        );
        jPanel48Layout.setVerticalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel48Layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jLabel186))
        );

        javax.swing.GroupLayout lblDaThueLayout = new javax.swing.GroupLayout(lblDaThue);
        lblDaThue.setLayout(lblDaThueLayout);
        lblDaThueLayout.setHorizontalGroup(
            lblDaThueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblDaThueLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel48, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, lblDaThueLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblDaThuee, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(84, 84, 84))
        );
        lblDaThueLayout.setVerticalGroup(
            lblDaThueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lblDaThueLayout.createSequentialGroup()
                .addComponent(jPanel48, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lblDaThuee, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        quanlyphong.add(lblDaThue, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 100, -1, 110));

        jPanel57.setBackground(new java.awt.Color(255, 255, 255));
        jPanel57.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel57.add(txtTimKiemPhong, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 37, 730, 40));

        jButton11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton11.setText("Tìm kiếm");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel57.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 40, 170, 40));

        jLabel187.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel187.setText("Tìm kiếm phòng");
        jPanel57.add(jLabel187, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 11, 111, -1));

        jButton6.setText("Reset");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel57.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 40, 190, 40));

        quanlyphong.add(jPanel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 240, 1250, 90));

        tb_Phong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Phòng", "Tòa nhà", "Số phòng", "Tầng", "Trạng thái", "Sức chứa", "Giá phòng", "Tiện nghi"
            }
        ));
        jScrollPane4.setViewportView(tb_Phong);

        quanlyphong.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 410, 1270, 450));

        lblTongPhong.setBackground(new java.awt.Color(102, 204, 255));
        lblTongPhong.setForeground(new java.awt.Color(102, 204, 255));
        lblTongPhong.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTongPhongg.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTongPhongg.setForeground(new java.awt.Color(255, 255, 255));
        lblTongPhongg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTongPhongg.setText("jLabel11");
        lblTongPhong.add(lblTongPhongg, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 56, 70, 30));

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        jLabel188.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel188.setText("Tổng phòng");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(jLabel188, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addGap(0, 5, Short.MAX_VALUE)
                .addComponent(jLabel188))
        );

        lblTongPhong.add(jPanel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 30));

        quanlyphong.add(lblTongPhong, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 100, 240, 110));

        jButton10.setBackground(new java.awt.Color(102, 204, 255));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("Xóa");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        quanlyphong.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 360, 150, 40));

        jButton13.setBackground(new java.awt.Color(102, 204, 255));
        jButton13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton13.setForeground(new java.awt.Color(255, 255, 255));
        jButton13.setText("Sửa");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        quanlyphong.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1210, 360, 150, 40));

        btnLox.setBackground(new java.awt.Color(102, 204, 255));
        btnLox.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLox.setForeground(new java.awt.Color(255, 255, 255));
        btnLox.setText("Lọc");
        btnLox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoxActionPerformed(evt);
            }
        });
        quanlyphong.add(btnLox, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 360, 140, 40));

        jLabel155.setBackground(new java.awt.Color(255, 153, 153));
        jLabel155.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        quanlyphong.add(jLabel155, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 40, 2710, 1000));

        jPanel5.add(quanlyphong, "card4");

        quanlysinhvien.setBackground(new java.awt.Color(102, 102, 0));
        quanlysinhvien.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel58.setBackground(new java.awt.Color(255, 255, 255));
        jPanel58.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel58.add(txtTimKiem1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 715, 45));

        jLabel192.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel192.setText("Tìm kiếm sinh viên");
        jPanel58.add(jLabel192, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 6, -1, -1));

        jToggleButton11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jToggleButton11.setText("Tìm kiếm");
        jToggleButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton11ActionPerformed(evt);
            }
        });
        jPanel58.add(jToggleButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 30, 200, 40));

        jButton27.setText("Reset");
        jButton27.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton27ActionPerformed(evt);
            }
        });
        jPanel58.add(jButton27, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, 210, 40));

        quanlysinhvien.add(jPanel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 70, 1240, 80));

        tb_SinhVien.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "MSV", "Họ Tên", "Email", "SDT", "Ngày Sinh", "Giới Tính", "Năm Học", "Địa Chỉ", "NLH", "SDT NLH", "Số Phòng"
            }
        ));
        tb_SinhVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tb_SinhVienMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(tb_SinhVien);

        quanlysinhvien.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, 1250, 490));

        jLabel191.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel191.setForeground(new java.awt.Color(255, 255, 255));
        jLabel191.setText("QUẢN LÝ SINH VIÊN");
        quanlysinhvien.add(jLabel191, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 0, -1, -1));

        jPanel49.setBackground(new java.awt.Color(51, 51, 255));

        javax.swing.GroupLayout jPanel49Layout = new javax.swing.GroupLayout(jPanel49);
        jPanel49.setLayout(jPanel49Layout);
        jPanel49Layout.setHorizontalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1470, Short.MAX_VALUE)
        );
        jPanel49Layout.setVerticalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        quanlysinhvien.add(jPanel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1470, 50));

        jButton21.setBackground(new java.awt.Color(102, 204, 255));
        jButton21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton21.setForeground(new java.awt.Color(255, 255, 255));
        jButton21.setText("Xóa");
        jButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton21ActionPerformed(evt);
            }
        });
        quanlysinhvien.add(jButton21, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 180, 140, 40));

        jButton4.setBackground(new java.awt.Color(102, 204, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Lọc");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        quanlysinhvien.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 180, 140, 40));

        jButton12.setBackground(new java.awt.Color(102, 204, 255));
        jButton12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("Sửa");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        quanlysinhvien.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 180, 140, 40));

        jLabel65.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        quanlysinhvien.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1700, 880));

        jPanel5.add(quanlysinhvien, "card5");

        quanlycongto.setBackground(new java.awt.Color(255, 204, 204));
        quanlycongto.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel59.setBackground(new java.awt.Color(51, 102, 255));

        jLabel193.setBackground(new java.awt.Color(255, 255, 255));
        jLabel193.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel193.setForeground(new java.awt.Color(255, 255, 255));
        jLabel193.setText("QUẢN LÝ CÔNG TƠ");

        javax.swing.GroupLayout jPanel59Layout = new javax.swing.GroupLayout(jPanel59);
        jPanel59.setLayout(jPanel59Layout);
        jPanel59Layout.setHorizontalGroup(
            jPanel59Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel59Layout.createSequentialGroup()
                .addGap(626, 626, 626)
                .addComponent(jLabel193, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(720, Short.MAX_VALUE))
        );
        jPanel59Layout.setVerticalGroup(
            jPanel59Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel59Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel193)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        quanlycongto.add(jPanel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1670, 50));

        jPanel64.setBackground(new java.awt.Color(255, 255, 255));
        jPanel64.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtTimKiemDN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemDNActionPerformed(evt);
            }
        });
        jPanel64.add(txtTimKiemDN, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 800, 40));

        jButton14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton14.setText("Tìm kiếm");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel64.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 40, 200, 40));

        jLabel198.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel198.setText("Tìm Kiếm phòng");
        jPanel64.add(jLabel198, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 11, 220, -1));

        jButton5.setText("Reset");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel64.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 40, 200, 40));

        quanlycongto.add(jPanel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 70, 1310, 100));

        tb_DienNuoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Tòa Nhà", "Tầng", "Số Phòng", "Tháng", "Năm", "Số ĐIện Cũ", "Số Điện Mới", "Số Nước Cũ", "Số Nước Mới", "Thành Tiền"
            }
        ));
        jScrollPane6.setViewportView(tb_DienNuoc);

        quanlycongto.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 230, 1310, 500));

        jButton2.setBackground(new java.awt.Color(102, 204, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Lọc");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        quanlycongto.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 180, 150, 40));

        jButton22.setBackground(new java.awt.Color(102, 204, 255));
        jButton22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton22.setForeground(new java.awt.Color(255, 255, 255));
        jButton22.setText("Xóa");
        jButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton22ActionPerformed(evt);
            }
        });
        quanlycongto.add(jButton22, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 180, 160, 40));

        jLabel199.setBackground(new java.awt.Color(255, 153, 153));
        jLabel199.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        quanlycongto.add(jLabel199, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 20, 2230, 940));

        jPanel5.add(quanlycongto, "card6");

        hoadon.setBackground(new java.awt.Color(102, 204, 255));

        jPanel65.setBackground(new java.awt.Color(51, 102, 255));

        jLabel200.setBackground(new java.awt.Color(255, 255, 255));
        jLabel200.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel200.setForeground(new java.awt.Color(255, 255, 255));
        jLabel200.setText("QUẢN LÝ HÓA ĐƠN");

        javax.swing.GroupLayout jPanel65Layout = new javax.swing.GroupLayout(jPanel65);
        jPanel65.setLayout(jPanel65Layout);
        jPanel65Layout.setHorizontalGroup(
            jPanel65Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel65Layout.createSequentialGroup()
                .addGap(626, 626, 626)
                .addComponent(jLabel200, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(750, Short.MAX_VALUE))
        );
        jPanel65Layout.setVerticalGroup(
            jPanel65Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel65Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel200)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanel66.setBackground(new java.awt.Color(255, 255, 255));
        jPanel66.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblChoThanhToan.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblChoThanhToan.setText("0");
        jPanel66.add(lblChoThanhToan, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 60, 40));

        jPanel54.setBackground(new java.awt.Color(51, 102, 255));

        jLabel206.setBackground(new java.awt.Color(102, 204, 255));
        jLabel206.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel206.setForeground(new java.awt.Color(255, 255, 255));
        jLabel206.setText("Chờ thanh toán");

        javax.swing.GroupLayout jPanel54Layout = new javax.swing.GroupLayout(jPanel54);
        jPanel54.setLayout(jPanel54Layout);
        jPanel54Layout.setHorizontalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel54Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel206, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel54Layout.setVerticalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel54Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel206)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel66.add(jPanel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 40));

        jPanel67.setBackground(new java.awt.Color(255, 255, 255));
        jPanel67.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTongDoanhThu.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTongDoanhThu.setText("0");
        jPanel67.add(lblTongDoanhThu, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 170, 40));

        jPanel53.setBackground(new java.awt.Color(51, 102, 255));

        jLabel202.setBackground(new java.awt.Color(102, 204, 255));
        jLabel202.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel202.setForeground(new java.awt.Color(255, 255, 255));
        jLabel202.setText("Tổng doanh thu");

        javax.swing.GroupLayout jPanel53Layout = new javax.swing.GroupLayout(jPanel53);
        jPanel53.setLayout(jPanel53Layout);
        jPanel53Layout.setHorizontalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel53Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel202, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel53Layout.setVerticalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel53Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addComponent(jLabel202)
                .addContainerGap())
        );

        jPanel67.add(jPanel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 40));

        jPanel68.setBackground(new java.awt.Color(255, 255, 255));

        lblTongHoaDon.setBackground(new java.awt.Color(102, 204, 255));
        lblTongHoaDon.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTongHoaDon.setText("0");

        jPanel56.setBackground(new java.awt.Color(51, 102, 255));

        jLabel212.setBackground(new java.awt.Color(102, 204, 255));
        jLabel212.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel212.setForeground(new java.awt.Color(255, 255, 255));
        jLabel212.setText("Đã hoàn thành");

        javax.swing.GroupLayout jPanel56Layout = new javax.swing.GroupLayout(jPanel56);
        jPanel56.setLayout(jPanel56Layout);
        jPanel56Layout.setHorizontalGroup(
            jPanel56Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel56Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel212, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel56Layout.setVerticalGroup(
            jPanel56Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel56Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel212)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel68Layout = new javax.swing.GroupLayout(jPanel68);
        jPanel68.setLayout(jPanel68Layout);
        jPanel68Layout.setHorizontalGroup(
            jPanel68Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel68Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel56, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel68Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblTongHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel68Layout.setVerticalGroup(
            jPanel68Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel68Layout.createSequentialGroup()
                .addComponent(jPanel56, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTongHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel69.setBackground(new java.awt.Color(255, 255, 255));

        lblDaThanhToan.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblDaThanhToan.setText("0");

        jPanel55.setBackground(new java.awt.Color(51, 102, 255));

        jLabel208.setBackground(new java.awt.Color(102, 204, 255));
        jLabel208.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel208.setForeground(new java.awt.Color(255, 255, 255));
        jLabel208.setText("Đã thanh toán");

        javax.swing.GroupLayout jPanel55Layout = new javax.swing.GroupLayout(jPanel55);
        jPanel55.setLayout(jPanel55Layout);
        jPanel55Layout.setHorizontalGroup(
            jPanel55Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel55Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel208, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(106, Short.MAX_VALUE))
        );
        jPanel55Layout.setVerticalGroup(
            jPanel55Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel55Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel208)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel69Layout = new javax.swing.GroupLayout(jPanel69);
        jPanel69.setLayout(jPanel69Layout);
        jPanel69Layout.setHorizontalGroup(
            jPanel69Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel69Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel55, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel69Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblDaThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel69Layout.setVerticalGroup(
            jPanel69Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel69Layout.createSequentialGroup()
                .addComponent(jPanel55, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblDaThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel70.setBackground(new java.awt.Color(255, 255, 255));
        jPanel70.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel70.add(txtTimKiemHD, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 730, 40));

        jButton16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton16.setText("Tìm kiếm");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel70.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 40, 160, 40));

        jLabel205.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel205.setText("Tìm Kiếm Sinh viên hoặc phòng");
        jPanel70.add(jLabel205, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 220, -1));

        jButton25.setText("Reset");
        jButton25.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton25ActionPerformed(evt);
            }
        });
        jPanel70.add(jButton25, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 40, 160, 40));

        jButton29.setText("Xuất File");
        jButton29.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton29ActionPerformed(evt);
            }
        });
        jPanel70.add(jButton29, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 40, 170, 40));

        tb_HoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Hóa Đơn", "Mã phòng", "Số phòng", "Mã SV", "Họ tên", "Tháng", "Năm", "Trạng Thái", "Hạn thanh toán", "Tiền nhà", "Tiền điện nước", "Tổng cộng"
            }
        ));
        jScrollPane7.setViewportView(tb_HoaDon);

        jButton24.setText("Lọc");
        jButton24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton24ActionPerformed(evt);
            }
        });

        jButton26.setText("Xóa");
        jButton26.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton26ActionPerformed(evt);
            }
        });

        jButton30.setText("Xuất Hóa Đơn");
        jButton30.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton30ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout hoadonLayout = new javax.swing.GroupLayout(hoadon);
        hoadon.setLayout(hoadonLayout);
        hoadonLayout.setHorizontalGroup(
            hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hoadonLayout.createSequentialGroup()
                .addComponent(jPanel65, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 157, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, hoadonLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton30, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton26, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton24, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(444, 444, 444))
            .addGroup(hoadonLayout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addGroup(hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel70, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 1310, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, hoadonLayout.createSequentialGroup()
                        .addGroup(hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel67, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(hoadonLayout.createSequentialGroup()
                                .addGap(350, 350, 350)
                                .addComponent(jPanel66, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel69, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(137, 137, 137)
                        .addComponent(jPanel68, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        hoadonLayout.setVerticalGroup(
            hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hoadonLayout.createSequentialGroup()
                .addComponent(jPanel65, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel68, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel69, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel66, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel67, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel70, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(hoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton26, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton24, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton30, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(227, 227, 227))
        );

        jPanel5.add(hoadon, "card7");

        thongke.setBackground(new java.awt.Color(102, 204, 255));
        thongke.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout jPanel50Layout = new javax.swing.GroupLayout(jPanel50);
        jPanel50.setLayout(jPanel50Layout);
        jPanel50Layout.setHorizontalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel50Layout.setVerticalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 335, Short.MAX_VALUE)
        );

        thongke.add(jPanel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 330, -1, -1));

        javax.swing.GroupLayout jPanel51Layout = new javax.swing.GroupLayout(jPanel51);
        jPanel51.setLayout(jPanel51Layout);
        jPanel51Layout.setHorizontalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel51Layout.setVerticalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 335, Short.MAX_VALUE)
        );

        thongke.add(jPanel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 330, -1, -1));

        jPanel71.setBackground(new java.awt.Color(255, 255, 255));

        lblTongHoaDon1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTongHoaDon1.setText("0");

        jPanel72.setBackground(new java.awt.Color(51, 102, 255));

        jLabel215.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel215.setForeground(new java.awt.Color(255, 255, 255));
        jLabel215.setText("Tổng hóa đơn");

        javax.swing.GroupLayout jPanel72Layout = new javax.swing.GroupLayout(jPanel72);
        jPanel72.setLayout(jPanel72Layout);
        jPanel72Layout.setHorizontalGroup(
            jPanel72Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel72Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel215, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel72Layout.setVerticalGroup(
            jPanel72Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel72Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel215)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel71Layout = new javax.swing.GroupLayout(jPanel71);
        jPanel71.setLayout(jPanel71Layout);
        jPanel71Layout.setHorizontalGroup(
            jPanel71Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel71Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel71Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTongHoaDon1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel71Layout.setVerticalGroup(
            jPanel71Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel71Layout.createSequentialGroup()
                .addComponent(jPanel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(lblTongHoaDon1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        thongke.add(jPanel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(1140, 130, -1, -1));

        jPanel73.setBackground(new java.awt.Color(255, 255, 255));
        jPanel73.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblChoThanhToan1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblChoThanhToan1.setText("0");
        jPanel73.add(lblChoThanhToan1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 190, 40));

        jPanel62.setBackground(new java.awt.Color(51, 102, 255));

        jLabel213.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel213.setForeground(new java.awt.Color(255, 255, 255));
        jLabel213.setText("Chờ thanh toán");

        javax.swing.GroupLayout jPanel62Layout = new javax.swing.GroupLayout(jPanel62);
        jPanel62.setLayout(jPanel62Layout);
        jPanel62Layout.setHorizontalGroup(
            jPanel62Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel62Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel213, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel62Layout.setVerticalGroup(
            jPanel62Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel62Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel213)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        jPanel73.add(jPanel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        thongke.add(jPanel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 130, 240, 130));

        jPanel74.setBackground(new java.awt.Color(255, 255, 255));
        jPanel74.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTongDoanhThu1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTongDoanhThu1.setText("0");
        jPanel74.add(lblTongDoanhThu1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 170, 40));

        jPanel61.setBackground(new java.awt.Color(51, 102, 255));

        jLabel210.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel210.setForeground(new java.awt.Color(255, 255, 255));
        jLabel210.setText("Tổng doanh thu");

        javax.swing.GroupLayout jPanel61Layout = new javax.swing.GroupLayout(jPanel61);
        jPanel61.setLayout(jPanel61Layout);
        jPanel61Layout.setHorizontalGroup(
            jPanel61Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel61Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel210, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(94, Short.MAX_VALUE))
        );
        jPanel61Layout.setVerticalGroup(
            jPanel61Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel61Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel210)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel74.add(jPanel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 40));

        thongke.add(jPanel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 240, 130));

        jPanel75.setBackground(new java.awt.Color(255, 255, 255));

        lblTyLeLapDay.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTyLeLapDay.setText("0");

        jPanel63.setBackground(new java.awt.Color(51, 102, 255));

        jLabel214.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel214.setForeground(new java.awt.Color(255, 255, 255));
        jLabel214.setText("Tỉ lệ lấp đầy");

        javax.swing.GroupLayout jPanel63Layout = new javax.swing.GroupLayout(jPanel63);
        jPanel63.setLayout(jPanel63Layout);
        jPanel63Layout.setHorizontalGroup(
            jPanel63Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel63Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel214, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(106, Short.MAX_VALUE))
        );
        jPanel63Layout.setVerticalGroup(
            jPanel63Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel63Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel214)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel75Layout = new javax.swing.GroupLayout(jPanel75);
        jPanel75.setLayout(jPanel75Layout);
        jPanel75Layout.setHorizontalGroup(
            jPanel75Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel75Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel63, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel75Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblTyLeLapDay, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel75Layout.setVerticalGroup(
            jPanel75Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel75Layout.createSequentialGroup()
                .addComponent(jPanel63, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTyLeLapDay, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        thongke.add(jPanel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 130, -1, 130));

        jPanel60.setBackground(new java.awt.Color(51, 51, 255));

        jLabel216.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel216.setForeground(new java.awt.Color(255, 255, 255));
        jLabel216.setText("THỐNG KÊ");

        javax.swing.GroupLayout jPanel60Layout = new javax.swing.GroupLayout(jPanel60);
        jPanel60.setLayout(jPanel60Layout);
        jPanel60Layout.setHorizontalGroup(
            jPanel60Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel60Layout.createSequentialGroup()
                .addGap(662, 662, 662)
                .addComponent(jLabel216, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(800, Short.MAX_VALUE))
        );
        jPanel60Layout.setVerticalGroup(
            jPanel60Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel60Layout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(jLabel216)
                .addGap(14, 14, 14))
        );

        thongke.add(jPanel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 60));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        thongke.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1620, 1100));

        jPanel5.add(thongke, "card8");

        TaiKhoan.setBackground(new java.awt.Color(153, 255, 255));

        javax.swing.GroupLayout TaiKhoanLayout = new javax.swing.GroupLayout(TaiKhoan);
        TaiKhoan.setLayout(TaiKhoanLayout);
        TaiKhoanLayout.setHorizontalGroup(
            TaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1857, Short.MAX_VALUE)
        );
        TaiKhoanLayout.setVerticalGroup(
            TaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 959, Short.MAX_VALUE)
        );

        jPanel5.add(TaiKhoan, "card3");

        sinhvien.setBackground(new java.awt.Color(255, 255, 255));
        sinhvien.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(0, 153, 255));

        jLabel40.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("ĐĂNG KÝ THÔNG TIN SINH VIÊN");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(555, 555, 555)
                .addComponent(jLabel40)
                .addContainerGap(822, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(jLabel40)
                .addGap(14, 14, 14))
        );

        sinhvien.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 70));

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel24.setBackground(new java.awt.Color(102, 204, 255));
        jPanel24.setForeground(new java.awt.Color(255, 255, 255));
        jPanel24.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel47.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-user-80.png"))); // NOI18N
        jPanel24.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 70, 80));

        jLabel48.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setText("THÔNG TIN SINH VIÊN MỚI");
        jPanel24.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, -1, -1));

        jLabel49.setBackground(new java.awt.Color(255, 255, 255));
        jLabel49.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(255, 255, 255));
        jLabel49.setText("Vui lòng điền đầy đủ thông tin bên dưới");
        jPanel24.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, -1, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-file-32.png"))); // NOI18N
        jButton1.setText("  ĐĂNG KÝ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel24.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 10, 187, 40));

        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBack.setText("Hủy");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        jPanel24.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 60, 190, -1));

        jPanel21.add(jPanel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 90));

        jLabel50.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel50.setText("Thông tin cá nhân");
        jPanel21.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, -1, -1));

        jLabel51.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel51.setText("Họ và Tên*");
        jPanel21.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, -1, -1));
        jPanel21.add(txtHoTen, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 270, 462, 36));

        jLabel53.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel53.setText("Ngày sinh *");
        jPanel21.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 470, -1, -1));

        jLabel54.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel54.setText("Số điện thoại *");
        jPanel21.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 390, -1, -1));

        jLabel55.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel55.setText("Email *");
        jPanel21.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 310, -1, -1));

        jLabel56.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel56.setText("Mã sinh viên *");
        jPanel21.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 150, -1, -1));
        jPanel21.add(txtMaSV, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 462, 36));
        jPanel21.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 340, 462, 36));
        jPanel21.add(txtSDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 420, 462, 36));
        jPanel21.add(txtNgaySinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 500, 462, 36));

        jLabel57.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel57.setText("Giới tính *");
        jPanel21.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 550, -1, -1));

        jLabel52.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel52.setText("Thông tin học tập");
        jPanel21.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 100, -1, -1));

        cbbGioiTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nam", "Nữ", " " }));
        cbbGioiTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbGioiTinhActionPerformed(evt);
            }
        });
        jPanel21.add(cbbGioiTinh, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 580, 462, 35));

        jLabel60.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel60.setText("Người liên hệ khẩn cấp *");
        jPanel21.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 320, -1, -1));
        jPanel21.add(txtNamHoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 180, 457, 36));
        jPanel21.add(txtDiaChi, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 260, 457, 50));

        jLabel62.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel62.setText("Năm học *");
        jPanel21.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 150, -1, -1));

        jLabel63.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel63.setText("Địa chỉ thường chú *");
        jPanel21.add(jLabel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 230, -1, -1));
        jPanel21.add(txtNguoiLH, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 350, 457, 36));

        jLabel64.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel64.setText("SĐT người liên hệ khẩn cấp *");
        jPanel21.add(jLabel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 390, -1, -1));
        jPanel21.add(jTextField10, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 6, 457, 36));
        jPanel21.add(txtSDTNLH, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 420, 457, 36));

        jLabel59.setForeground(new java.awt.Color(153, 153, 153));
        jLabel59.setText("______________________________________________________________________________________________________________________________");
        jPanel21.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 130, 510, -1));

        jLabel67.setForeground(new java.awt.Color(153, 153, 153));
        jLabel67.setText("______________________________________________________________________________________________________________________________");
        jPanel21.add(jLabel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 510, -1));

        cbbSoPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A101", "A102", "A103", "A104", "A105", "B101", "B102", "B103", "B104", "B105", "C101", "C102", "C103", "C104", "C105", " " }));
        cbbSoPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbSoPhongActionPerformed(evt);
            }
        });
        jPanel21.add(cbbSoPhong, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 500, 462, 35));

        jLabel61.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel61.setText("Số phòng");
        jPanel21.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 470, -1, -1));

        sinhvien.add(jPanel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 80, 1330, 660));

        jLabel46.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        sinhvien.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1700, 870));

        jPanel5.add(sinhvien, "card2");

        chisodien1.setBackground(new java.awt.Color(255, 255, 255));
        chisodien1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(0, 153, 255));

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("CẬP NHẬT CHỈ SỐ ĐIỆN NƯỚC");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(588, 588, 588)
                .addComponent(jLabel42)
                .addContainerGap(815, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel42)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        chisodien1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 50));

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel26.setBackground(new java.awt.Color(0, 204, 51));
        jPanel26.setForeground(new java.awt.Color(255, 255, 255));
        jPanel26.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel66.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-electric-64.png"))); // NOI18N
        jPanel26.add(jLabel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jLabel68.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(255, 255, 255));
        jLabel68.setText("Cập nhật chỉ số điện nước");
        jPanel26.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, -1));

        jLabel69.setBackground(new java.awt.Color(255, 255, 255));
        jLabel69.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel69.setForeground(new java.awt.Color(255, 255, 255));
        jLabel69.setText("Thống kê điện nước và cập nhật từng tháng");
        jPanel26.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, -1, -1));

        btnThemDienNuoc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThemDienNuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-file-32.png"))); // NOI18N
        btnThemDienNuoc.setText("Cập nhật");
        btnThemDienNuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemDienNuocActionPerformed(evt);
            }
        });
        jPanel26.add(btnThemDienNuoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 10, 170, 40));

        jToggleButton1.setText("Hủy bỏ");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });
        jPanel26.add(jToggleButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 60, 170, -1));

        jPanel25.add(jPanel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 90));
        jPanel25.add(jTextField21, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 6, 457, 36));

        cbbToaNha2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C" }));
        cbbToaNha2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbToaNha2ActionPerformed(evt);
            }
        });
        jPanel25.add(cbbToaNha2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 360, 40));

        jLabel82.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel82.setText("Chọn tầng");
        jPanel25.add(jLabel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 110, -1, -1));

        jLabel70.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel70.setText("# Chỉ số phòng");

        jLabel81.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel81.setText("Số phòng *");

        jLabel84.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel84.setText("Năm");

        jLabel85.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel85.setText("Tháng");

        cbbThang2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", " " }));
        cbbThang2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbThang2ActionPerformed(evt);
            }
        });

        cbbNam2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2022", "2023", "2024", "2025", " ", " " }));
        cbbNam2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbNam2ActionPerformed(evt);
            }
        });

        jPanel28.setBackground(new java.awt.Color(255, 255, 255));
        jPanel28.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel28.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel71.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel71.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-electric-30.png"))); // NOI18N
        jLabel71.setText("Điện");
        jPanel28.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        txtSoDienMoi2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSoDienMoi2KeyReleased(evt);
            }
        });
        jPanel28.add(txtSoDienMoi2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 235, 34));

        txtSoDienCu2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSoDienCu2KeyReleased(evt);
            }
        });
        jPanel28.add(txtSoDienCu2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 230, 34));

        jLabel88.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel88.setText("Chỉ số cũ (KWh)");
        jPanel28.add(jLabel88, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jPanel29.setBackground(new java.awt.Color(255, 255, 153));
        jPanel29.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel86.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel86.setText("Tiêu thụ");

        jLabel87.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel87.setText("Thành tiền");

        jLabel90.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel90.setText("0");

        jLabel91.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel91.setText("KWh");

        jLabel92.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel92.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel92.setText("0");

        javax.swing.GroupLayout jPanel29Layout = new javax.swing.GroupLayout(jPanel29);
        jPanel29.setLayout(jPanel29Layout);
        jPanel29Layout.setHorizontalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel29Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel86)
                    .addComponent(jLabel87))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 188, Short.MAX_VALUE)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel29Layout.createSequentialGroup()
                        .addComponent(jLabel90)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel91)
                        .addGap(7, 7, 7))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel29Layout.createSequentialGroup()
                        .addComponent(jLabel92, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))))
        );
        jPanel29Layout.setVerticalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel29Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel86)
                    .addComponent(jLabel90)
                    .addComponent(jLabel91))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel87)
                    .addComponent(jLabel92))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel28.add(jPanel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 500, 70));

        jLabel89.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel89.setText("Chỉ số mới (KWh)");
        jPanel28.add(jLabel89, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, -1, -1));

        jPanel31.setBackground(new java.awt.Color(255, 255, 255));
        jPanel31.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel31.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel73.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel73.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-water-30.png"))); // NOI18N
        jLabel73.setText("Nước");
        jPanel31.add(jLabel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 9, -1, -1));

        txtSoNuocMoi2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSoNuocMoi2KeyReleased(evt);
            }
        });
        jPanel31.add(txtSoNuocMoi2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 235, 34));

        txtSoNuocCu2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSoNuocCu2KeyReleased(evt);
            }
        });
        jPanel31.add(txtSoNuocCu2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 230, 34));

        jPanel32.setBackground(new java.awt.Color(153, 204, 255));
        jPanel32.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel94.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel94.setText("Tiêu thụ");

        jLabel95.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel95.setText("Thành tiền");

        jLabel96.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel96.setText("0");

        jLabel97.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel97.setText("m3");

        jLabel98.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel98.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel98.setText("0");

        javax.swing.GroupLayout jPanel32Layout = new javax.swing.GroupLayout(jPanel32);
        jPanel32.setLayout(jPanel32Layout);
        jPanel32Layout.setHorizontalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel32Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel94)
                    .addComponent(jLabel95))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 207, Short.MAX_VALUE)
                .addGroup(jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel32Layout.createSequentialGroup()
                        .addComponent(jLabel96)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel97)
                        .addGap(7, 7, 7))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel32Layout.createSequentialGroup()
                        .addComponent(jLabel98, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19))))
        );
        jPanel32Layout.setVerticalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel32Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel94)
                    .addComponent(jLabel96)
                    .addComponent(jLabel97))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel95)
                    .addComponent(jLabel98))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel31.add(jPanel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 500, 70));

        jLabel100.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel100.setText("Chỉ số cũ (m3)");
        jPanel31.add(jLabel100, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        jLabel101.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel101.setText("Chỉ số mới (m3)");
        jPanel31.add(jLabel101, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, -1, -1));

        jPanel30.setBackground(new java.awt.Color(204, 255, 204));

        jLabel72.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel72.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-billing-machine-48.png"))); // NOI18N
        jLabel72.setText("Tổng tiền phòng:");

        txtThanhTien2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtThanhTien2.setForeground(new java.awt.Color(0, 204, 51));
        txtThanhTien2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtThanhTien2.setText("0");

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel72)
                .addGap(18, 18, 18)
                .addComponent(txtThanhTien2, javax.swing.GroupLayout.DEFAULT_SIZE, 831, Short.MAX_VALUE)
                .addGap(42, 42, 42))
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel72)
                    .addComponent(txtThanhTien2))
                .addGap(29, 29, 29))
        );

        cbbSoPhong2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A101", "A102", "A103", "A104", "A105", "B101", "B102", "B103", "B104", "B105", "C101", "C102", "C103", "C104", "C105", " " }));
        cbbSoPhong2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbSoPhong2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel27Layout = new javax.swing.GroupLayout(jPanel27);
        jPanel27.setLayout(jPanel27Layout);
        jPanel27Layout.setHorizontalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel27Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel27Layout.createSequentialGroup()
                        .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel81)
                            .addComponent(jLabel70)
                            .addComponent(cbbSoPhong2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(102, 102, 102)
                        .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel85)
                            .addComponent(cbbThang2, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(73, 73, 73)
                        .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbbNam2, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel84))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel27Layout.createSequentialGroup()
                        .addComponent(jPanel28, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel27Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );
        jPanel27Layout.setVerticalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel27Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel70)
                .addGap(18, 18, 18)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel81)
                    .addComponent(jLabel85)
                    .addComponent(jLabel84))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel27Layout.createSequentialGroup()
                        .addComponent(cbbNam2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel28, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel30, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbbThang2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbbSoPhong2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8))
        );

        jPanel25.add(jPanel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 1200, 450));

        jLabel83.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel83.setText("Tòa nhà");
        jPanel25.add(jLabel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 110, -1, -1));

        cbbTang2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));
        cbbTang2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbTang2ActionPerformed(evt);
            }
        });
        jPanel25.add(cbbTang2, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 140, 360, 36));

        chisodien1.add(jPanel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 60, 1330, 660));

        jLabel58.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        jLabel58.setPreferredSize(new java.awt.Dimension(1708, 900));
        chisodien1.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 1700, 790));

        jPanel5.add(chisodien1, "card2");

        capnhatthongtinphong.setBackground(new java.awt.Color(255, 255, 255));
        capnhatthongtinphong.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setBackground(new java.awt.Color(0, 153, 255));

        jLabel41.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(255, 255, 255));
        jLabel41.setText("CẬP NHẬT THÔNG TIN PHÒNG");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(537, 537, 537)
                .addComponent(jLabel41)
                .addContainerGap(678, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(jLabel41)
                .addGap(0, 12, Short.MAX_VALUE))
        );

        capnhatthongtinphong.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 60));

        jPanel33.setBackground(new java.awt.Color(255, 255, 255));
        jPanel33.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel34.setBackground(new java.awt.Color(255, 153, 102));
        jPanel34.setForeground(new java.awt.Color(255, 255, 255));
        jPanel34.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel76.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-room-48.png"))); // NOI18N
        jPanel34.add(jLabel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        jLabel77.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(255, 255, 255));
        jLabel77.setText("Cập nhật thông tin phòng");
        jPanel34.add(jLabel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, -1, -1));

        jLabel78.setBackground(new java.awt.Color(255, 255, 255));
        jLabel78.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(255, 255, 255));
        jLabel78.setText("câp nhật sửa và thêm thông tin các phòng ký túc");
        jPanel34.add(jLabel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 60, -1, -1));

        btnThemPhong.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThemPhong.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-file-32.png"))); // NOI18N
        btnThemPhong.setText("Cập nhật");
        btnThemPhong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemPhongActionPerformed(evt);
            }
        });
        jPanel34.add(btnThemPhong, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 10, 187, 40));

        jToggleButton5.setText("Hủy bỏ");
        jToggleButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton5ActionPerformed(evt);
            }
        });
        jPanel34.add(jToggleButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 60, 190, -1));

        jPanel33.add(jPanel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 100));

        jLabel102.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel102.setText("Giá thuê phòng (VNĐ/tháng) *");
        jPanel33.add(jLabel102, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 300, -1, -1));
        jPanel33.add(jTextField22, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 6, 457, 36));

        jLabel103.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel103.setText("Trạng thái *");
        jPanel33.add(jLabel103, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 210, -1, -1));

        cbbTrangThai3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Còn trống", "Có người ở", " ", " " }));
        jPanel33.add(cbbTrangThai3, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 240, 400, 40));

        jLabel128.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel128.setText("Chọn tòa nhà");
        jPanel33.add(jLabel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, -1, -1));
        jPanel33.add(txtGiaPhong3, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 330, 400, 37));

        jLabel161.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel161.setText("Tầng *");
        jPanel33.add(jLabel161, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, -1, -1));

        jLabel162.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel162.setText("Sức chứa *");
        jPanel33.add(jLabel162, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 300, -1, -1));

        cbbTang3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));
        jPanel33.add(cbbTang3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 240, 400, 40));

        jLabel104.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel104.setText("Chọn phòng");
        jPanel33.add(jLabel104, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 120, -1, -1));

        cbbToaNha3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C", " " }));
        jPanel33.add(cbbToaNha3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 150, 400, 40));
        jPanel33.add(txtSucChua3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 330, 400, 37));
        jPanel33.add(chbTuLanh, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 470, -1, -1));
        jPanel33.add(chbBanHoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 470, -1, -1));

        chbWifi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chbWifiActionPerformed(evt);
            }
        });
        jPanel33.add(chbWifi, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 460, -1, -1));
        jPanel33.add(chbDieuHoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 470, -1, -1));

        jLabel164.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel164.setText("Tiện nghi");
        jPanel33.add(jLabel164, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, -1, -1));

        jLabel79.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-restaurant-table-16.png"))); // NOI18N
        jLabel79.setText("Bàn học");
        jPanel33.add(jLabel79, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 470, -1, -1));

        jLabel106.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-wi-fi-16.png"))); // NOI18N
        jLabel106.setText("Wifi");
        jPanel33.add(jLabel106, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 460, 60, 20));

        jLabel107.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-fridge-16.png"))); // NOI18N
        jLabel107.setText("Tủ lạnh");
        jPanel33.add(jLabel107, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 470, -1, -1));

        jLabel108.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-snowflake-16.png"))); // NOI18N
        jLabel108.setText("Đều hòa");
        jPanel33.add(jLabel108, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 470, 80, 20));

        cbbSoPhong3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A101", "A102", "A103", "A104", "A105", "B101", "B102", "B103", "B104", "B105", "C101", "C102", "C103", "C104", "C105" }));
        jPanel33.add(cbbSoPhong3, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 150, 400, 40));

        capnhatthongtinphong.add(jPanel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 1190, 620));

        jLabel160.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        capnhatthongtinphong.add(jLabel160, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 1700, 880));

        jPanel5.add(capnhatthongtinphong, "card2");

        taohoadon.setBackground(new java.awt.Color(255, 255, 255));
        taohoadon.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setBackground(new java.awt.Color(0, 153, 255));

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("TẠO HÓA ĐƠN");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(686, 686, 686)
                .addComponent(jLabel43)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jLabel43)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        taohoadon.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 40));

        jPanel35.setBackground(new java.awt.Color(255, 255, 255));
        jPanel35.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel36.setBackground(new java.awt.Color(0, 0, 204));
        jPanel36.setForeground(new java.awt.Color(255, 255, 255));
        jPanel36.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel109.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/icons8-billing-machine-48.png"))); // NOI18N
        jPanel36.add(jLabel109, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel110.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel110.setForeground(new java.awt.Color(255, 255, 255));
        jLabel110.setText("Cập nhật hóa đơn thanh toán");
        jPanel36.add(jLabel110, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, -1));

        jLabel111.setBackground(new java.awt.Color(255, 255, 255));
        jLabel111.setFont(new java.awt.Font("Segoe UI", 2, 18)); // NOI18N
        jLabel111.setForeground(new java.awt.Color(255, 255, 255));
        jLabel111.setText("Cập nhật số tiền sinh viên phải thanh toán trong một tháng");
        jPanel36.add(jLabel111, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 40, -1, -1));

        jToggleButton10.setText("Hủy bỏ");
        jToggleButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton10ActionPerformed(evt);
            }
        });
        jPanel36.add(jToggleButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 60, 180, -1));

        mauhd.setBackground(new java.awt.Color(153, 204, 255));

        javax.swing.GroupLayout mauhdLayout = new javax.swing.GroupLayout(mauhd);
        mauhd.setLayout(mauhdLayout);
        mauhdLayout.setHorizontalGroup(
            mauhdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 780, Short.MAX_VALUE)
        );
        mauhdLayout.setVerticalGroup(
            mauhdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 630, Short.MAX_VALUE)
        );

        jPanel36.add(mauhd, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 130, 780, 630));

        btnXemTruoc1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXemTruoc1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-file-32.png"))); // NOI18N
        btnXemTruoc1.setText("Cập Nhật");
        btnXemTruoc1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemTruoc1ActionPerformed(evt);
            }
        });
        jPanel36.add(btnXemTruoc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 10, 180, 40));

        jPanel35.add(jPanel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1330, 90));

        jLabel112.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel112.setText("Tổng cộng");
        jPanel35.add(jLabel112, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 610, -1, -1));
        jPanel35.add(jTextField23, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 6, 457, 36));

        jLabel113.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel113.setText("Trạng thái *");
        jPanel35.add(jLabel113, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 340, -1, -1));

        cbbThang4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));
        jPanel35.add(cbbThang4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 400, 40));

        jLabel129.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel129.setText("Chi tiết hóa đơn");
        jPanel35.add(jLabel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 410, -1, -1));

        cbbHanThanhToan4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "5 ngày", "10 ngày", "15 ngày" }));
        jPanel35.add(cbbHanThanhToan4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 370, 400, 40));

        jLabel166.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel166.setText("Tháng *");
        jPanel35.add(jLabel166, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 260, -1, -1));

        cbbNam4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2022", "2023", "2024", "2025", " " }));
        jPanel35.add(cbbNam4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 290, 400, 40));

        jLabel115.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel115.setText("Hạn thanh toán *");
        jPanel35.add(jLabel115, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 340, -1, -1));
        jPanel35.add(txtThanhTien4, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 470, 200, 37));

        cbbTrangThai4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đã thanh toán", "Chưa thanh toán" }));
        jPanel35.add(cbbTrangThai4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 370, 400, 40));

        jLabel130.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel130.setText("Thành tiền");
        jPanel35.add(jLabel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 440, -1, -1));

        jLabel132.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel132.setText("Tiền nhà");
        jPanel35.add(jLabel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 450, -1, -1));
        jPanel35.add(txtTienNha4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 470, 310, 37));

        jLabel133.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel133.setText("Tiền điện + nước");
        jPanel35.add(jLabel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 440, -1, -1));
        jPanel35.add(txtTienDienNuoc4, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 470, 230, 37));

        jLabel116.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel116.setText("Năm *");
        jPanel35.add(jLabel116, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 250, -1, -1));

        jLabel118.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel118.setText("VAT (10%) :");
        jPanel35.add(jLabel118, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 560, -1, -1));

        jLabel119.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel119.setText("Tạm tính :");
        jPanel35.add(jLabel119, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 530, -1, -1));

        txtTongCong4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtTongCong4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtTongCong4.setText("0");
        jPanel35.add(txtTongCong4, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 610, 160, -1));

        txtTamTinh4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtTamTinh4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtTamTinh4.setText("0");
        txtTamTinh4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel35.add(txtTamTinh4, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 530, 160, -1));

        jLabel122.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel122.setText("___________________________________________");
        jPanel35.add(jLabel122, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 580, -1, -1));

        txtVAT4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtVAT4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtVAT4.setText("0");
        jPanel35.add(txtVAT4, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 560, 160, -1));

        cbbTang4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3" }));
        jPanel35.add(cbbTang4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 130, 310, 40));

        jLabel163.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel163.setText("Tầng *");
        jPanel35.add(jLabel163, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 100, 160, 20));

        cbbToaNha4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C", " " }));
        jPanel35.add(cbbToaNha4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 280, 40));

        jLabel156.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel156.setText("Chọn tòa nhà");
        jPanel35.add(jLabel156, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, -1, -1));

        cbbSoPhong4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A101", "A102", "A103", "A104", "A105", "B101", "B102", "B103", "B104", "B105", "C101", "C102", "C103", "C104", "C105" }));
        cbbSoPhong4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbSoPhong4ActionPerformed(evt);
            }
        });
        jPanel35.add(cbbSoPhong4, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 130, 310, 40));

        jLabel105.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel105.setText("Chọn phòng");
        jPanel35.add(jLabel105, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 100, 110, -1));

        btnXemTruoc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXemTruoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon phu/icons8-file-32.png"))); // NOI18N
        btnXemTruoc.setText("Xem trước");
        btnXemTruoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXemTruocActionPerformed(evt);
            }
        });
        jPanel35.add(btnXemTruoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 530, 150, 40));
        jPanel35.add(txtMaSV4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, 280, 37));

        jLabel134.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel134.setText("Mã Sinh Viên");
        jPanel35.add(jLabel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, -1, -1));

        jLabel157.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel157.setText("Họ Tên");
        jPanel35.add(jLabel157, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 180, -1, -1));
        jPanel35.add(txtMaPhong4, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 210, 310, 37));

        jLabel158.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel158.setText("Mã Phòng");
        jPanel35.add(jLabel158, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 180, -1, -1));

        cbbHoTen4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbbHoTen4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbbHoTen4ItemStateChanged(evt);
            }
        });
        cbbHoTen4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbHoTen4ActionPerformed(evt);
            }
        });
        jPanel35.add(cbbHoTen4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 210, 310, 40));

        taohoadon.add(jPanel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 40, 1190, 710));

        jLabel169.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        taohoadon.add(jLabel169, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 1700, 900));

        jPanel5.add(taohoadon, "card2");

        chuyenphong.setBackground(new java.awt.Color(255, 255, 255));
        chuyenphong.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel11.setBackground(new java.awt.Color(0, 153, 255));

        jLabel126.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel126.setForeground(new java.awt.Color(255, 255, 255));
        jLabel126.setText("CHUYỂN - TRẢ PHÒNG");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(619, 619, 619)
                .addComponent(jLabel126, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(798, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel126)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        chuyenphong.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 50));

        jPanel37.setBackground(new java.awt.Color(255, 255, 255));

        jLabel135.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel135.setText("Chờ duyệt");

        lblChoDuyet.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblChoDuyet.setText("0");

        javax.swing.GroupLayout jPanel37Layout = new javax.swing.GroupLayout(jPanel37);
        jPanel37.setLayout(jPanel37Layout);
        jPanel37Layout.setHorizontalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel37Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChoDuyet, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel135, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(120, Short.MAX_VALUE))
        );
        jPanel37Layout.setVerticalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel37Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel135)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblChoDuyet)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        chuyenphong.add(jPanel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 260, 120));

        jPanel38.setBackground(new java.awt.Color(255, 255, 255));

        jLabel136.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel136.setText("Đã duyệt");

        lblDaDuyet.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblDaDuyet.setText("0");

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDaDuyet, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel136, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(128, Short.MAX_VALUE))
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel136)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDaDuyet)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        chuyenphong.add(jPanel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, 260, 120));

        jPanel39.setBackground(new java.awt.Color(255, 255, 255));

        jLabel127.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel127.setText("Hoàn thành");

        lblHoanThanh.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblHoanThanh.setText("0");

        javax.swing.GroupLayout jPanel39Layout = new javax.swing.GroupLayout(jPanel39);
        jPanel39.setLayout(jPanel39Layout);
        jPanel39Layout.setHorizontalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel39Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHoanThanh, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel127, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel39Layout.setVerticalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel39Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel127)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(lblHoanThanh)
                .addGap(21, 21, 21))
        );

        chuyenphong.add(jPanel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 130, -1, 120));

        jPanel40.setBackground(new java.awt.Color(255, 255, 255));

        jLabel137.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel137.setText("Tổng yêu cầu");

        lblTongYeuCau.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblTongYeuCau.setText("0");

        javax.swing.GroupLayout jPanel40Layout = new javax.swing.GroupLayout(jPanel40);
        jPanel40.setLayout(jPanel40Layout);
        jPanel40Layout.setHorizontalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel40Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTongYeuCau, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel137, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel40Layout.setVerticalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel40Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel137)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(lblTongYeuCau)
                .addGap(22, 22, 22))
        );

        chuyenphong.add(jPanel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 130, -1, 120));

        jPanel41.setBackground(new java.awt.Color(255, 255, 255));

        jLabel138.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel138.setText("Tìm kiếm theo yêu cầu");

        jButton18.setText("Tìm kiếm");
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });

        jButton20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton20.setText("Cập nhật");
        jButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton20ActionPerformed(evt);
            }
        });

        jButton17.setText("Tạo yêu cầu");
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel41Layout = new javax.swing.GroupLayout(jPanel41);
        jPanel41.setLayout(jPanel41Layout);
        jPanel41Layout.setHorizontalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel41Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel41Layout.createSequentialGroup()
                        .addComponent(jLabel138, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(1107, Short.MAX_VALUE))
                    .addGroup(jPanel41Layout.createSequentialGroup()
                        .addComponent(txtTimKiem5, javax.swing.GroupLayout.PREFERRED_SIZE, 753, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton18, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton20, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))))
        );
        jPanel41Layout.setVerticalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel41Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel138)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton18, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton20, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43))
        );

        chuyenphong.add(jPanel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 1320, 80));

        jButton15.setBackground(new java.awt.Color(51, 204, 255));
        jButton15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton15.setForeground(new java.awt.Color(255, 255, 255));
        jButton15.setText("Reset");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        chuyenphong.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(1290, 400, 150, 30));

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("CẬP NHẬT CHUYỂN - TRẢ PHÒNG");
        chuyenphong.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        baocao.setBackground(new java.awt.Color(255, 255, 255));
        baocao.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tb_ChuyenPhong.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã sinh viên", "Họ Tên", "Phòng hiện tại", "Phòng mới", "Loại yêu cầu", "Ngày thực hiện", "Trạng thái", "Ghi chú"
            }
        ));
        jScrollPane2.setViewportView(tb_ChuyenPhong);

        baocao.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 440, 1330, 270));

        jButton23.setBackground(new java.awt.Color(51, 204, 255));
        jButton23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton23.setForeground(new java.awt.Color(255, 255, 255));
        jButton23.setText("Xóa");
        jButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton23ActionPerformed(evt);
            }
        });
        baocao.add(jButton23, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 400, 130, 30));

        btnLoc.setBackground(new java.awt.Color(102, 204, 255));
        btnLoc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoc.setForeground(new java.awt.Color(255, 255, 255));
        btnLoc.setText("Lọc");
        btnLoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocActionPerformed(evt);
            }
        });
        baocao.add(btnLoc, new org.netbeans.lib.awtextra.AbsoluteConstraints(1130, 400, 130, 30));

        jLabel170.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        jLabel170.setPreferredSize(new java.awt.Dimension(1525, 900));
        baocao.add(jLabel170, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 50, 1610, 890));

        chuyenphong.add(baocao, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel5.add(chuyenphong, "card2");

        Baocaosuco.setBackground(new java.awt.Color(255, 255, 255));
        Baocaosuco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel42.setBackground(new java.awt.Color(0, 153, 255));

        jLabel143.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel143.setForeground(new java.awt.Color(255, 255, 255));
        jLabel143.setText("Báo cáo sự cố");

        javax.swing.GroupLayout jPanel42Layout = new javax.swing.GroupLayout(jPanel42);
        jPanel42.setLayout(jPanel42Layout);
        jPanel42Layout.setHorizontalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel42Layout.createSequentialGroup()
                .addGap(569, 569, 569)
                .addComponent(jLabel143, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(848, Short.MAX_VALUE))
        );
        jPanel42Layout.setVerticalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel42Layout.createSequentialGroup()
                .addComponent(jLabel143)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        Baocaosuco.add(jPanel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1750, 50));

        jPanel43.setBackground(new java.awt.Color(255, 255, 255));

        jLabel144.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel144.setText("Chờ xử lý");

        lblChoXuLy.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblChoXuLy.setText("0");

        javax.swing.GroupLayout jPanel43Layout = new javax.swing.GroupLayout(jPanel43);
        jPanel43.setLayout(jPanel43Layout);
        jPanel43Layout.setHorizontalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel43Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChoXuLy, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel144, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(120, Short.MAX_VALUE))
        );
        jPanel43Layout.setVerticalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel43Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel144)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblChoXuLy)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        Baocaosuco.add(jPanel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 260, 120));

        jPanel44.setBackground(new java.awt.Color(255, 255, 255));

        jLabel146.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel146.setText("Đang xử lý");

        lblDangXuLy.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblDangXuLy.setText("0");

        javax.swing.GroupLayout jPanel44Layout = new javax.swing.GroupLayout(jPanel44);
        jPanel44.setLayout(jPanel44Layout);
        jPanel44Layout.setHorizontalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel44Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDangXuLy, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel146, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(128, Short.MAX_VALUE))
        );
        jPanel44Layout.setVerticalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel44Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel146)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDangXuLy)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        Baocaosuco.add(jPanel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, 260, 120));

        jPanel45.setBackground(new java.awt.Color(255, 255, 255));

        jLabel148.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel148.setText("Hoàn Thành");

        lblHoanThanh2.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblHoanThanh2.setText("0");

        javax.swing.GroupLayout jPanel45Layout = new javax.swing.GroupLayout(jPanel45);
        jPanel45.setLayout(jPanel45Layout);
        jPanel45Layout.setHorizontalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel45Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHoanThanh2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel148, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel45Layout.setVerticalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel45Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel148)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addComponent(lblHoanThanh2)
                .addGap(21, 21, 21))
        );

        Baocaosuco.add(jPanel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 130, -1, 120));

        jPanel46.setBackground(new java.awt.Color(255, 255, 255));

        jLabel150.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel150.setText("Khẩn cấp");

        lblKhanCap.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblKhanCap.setText("0");

        javax.swing.GroupLayout jPanel46Layout = new javax.swing.GroupLayout(jPanel46);
        jPanel46.setLayout(jPanel46Layout);
        jPanel46Layout.setHorizontalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel46Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKhanCap, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel150, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel46Layout.setVerticalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel46Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel150)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(lblKhanCap)
                .addGap(22, 22, 22))
        );

        Baocaosuco.add(jPanel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 130, -1, 120));

        jPanel47.setBackground(new java.awt.Color(255, 255, 255));
        jPanel47.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel47.add(txtTimKiem6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 800, 40));

        jLabel152.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel152.setText("Tìm kiếm theo sự cố");
        jPanel47.add(jLabel152, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 187, -1));

        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTimKiem.setText("Tìm kiếm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });
        jPanel47.add(btnTimKiem, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 30, 150, 40));

        Xóa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Xóa.setText("Xóa");
        Xóa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                XóaActionPerformed(evt);
            }
        });
        jPanel47.add(Xóa, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 30, 110, 40));

        jButton19.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton19.setText("Tạo yêu cầu");
        jButton19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton19ActionPerformed(evt);
            }
        });
        jPanel47.add(jButton19, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, 140, 40));

        Baocaosuco.add(jPanel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 1320, 80));

        tb_SuCo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã sinh viên", "Họ Tên sinh viên", "Phòng hiện tại", "Trạng thái", "Loại sự cố", "Người phụ trách", "Tên sự cố", "Mô tả"
            }
        ));
        jScrollPane3.setViewportView(tb_SuCo);

        Baocaosuco.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 450, 1330, 270));

        jLabel153.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel153.setForeground(new java.awt.Color(255, 255, 255));
        jLabel153.setText("CẬP NHẬT CHUYỂN - TRẢ PHÒNG");
        Baocaosuco.add(jLabel153, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        baocao1.setBackground(new java.awt.Color(255, 255, 255));
        baocao1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnLoc2.setBackground(new java.awt.Color(102, 204, 255));
        btnLoc2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLoc2.setForeground(new java.awt.Color(255, 255, 255));
        btnLoc2.setText("Lọc");
        btnLoc2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoc2ActionPerformed(evt);
            }
        });
        baocao1.add(btnLoc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 390, 120, 30));

        jButton8.setBackground(new java.awt.Color(102, 204, 255));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Cập nhật");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        baocao1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1170, 390, 120, 30));

        jButton7.setBackground(new java.awt.Color(102, 204, 255));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Reset");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        baocao1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1310, 390, 130, 30));

        jLabel171.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Anh/anhtr - Copy.jpg"))); // NOI18N
        jLabel171.setPreferredSize(new java.awt.Dimension(1525, 900));
        baocao1.add(jLabel171, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 50, 1610, 890));

        Baocaosuco.add(baocao1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel5.add(Baocaosuco, "card2");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(pnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(1159, 1159, 1159)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 1857, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(262, 262, 262)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 959, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(3, 3, 3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 1857, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 1004, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(jPanel2);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
       
    }//GEN-LAST:event_jLabel14MouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
     
        closeMenubar();
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        // TODO add your handling code here:
        openMenubar();
        this.quanlycongto.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.sinhvien.setVisible(false);
        this.chisodien1.setVisible(false);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
        this.capnhatthongtinphong.setVisible(false);
        this.taohoadon.setVisible(false);
        this.chuyenphong.setVisible(false);
        this.Baocaosuco.setVisible(false);
        this.quanlyphong.setVisible(false);
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jToggleButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton2ActionPerformed
        // TODO add your handling code here:
        this.quanlycongto.setVisible(true);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
        showDienNuoc();

    }//GEN-LAST:event_jToggleButton2ActionPerformed

    private void jToggleButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton6ActionPerformed
        // TODO add your handling code here:
        this.hoadon.setVisible(true);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);

        showHoaDon();
    }//GEN-LAST:event_jToggleButton6ActionPerformed

    public void updateDB() {
    }
    private void jToggleButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton7ActionPerformed
        // TODO add your handling code here:
        this.thongke.setVisible(true);
        this.lblTongHoaDon1.setText(String.valueOf(Integer.parseInt(this.lblChoThanhToan.getText()) + Integer.parseInt(this.lblDaThanhToan.getText())));
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jToggleButton7ActionPerformed

    private void jToggleButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton4ActionPerformed
        // TODO add your handling code here:
        this.home.setVisible(true);
        this.sinhvien.setVisible(false);
        this.chisodien1.setVisible(false);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
        this.capnhatthongtinphong.setVisible(false);
        this.taohoadon.setVisible(false);
        this.chuyenphong.setVisible(false);
        this.Baocaosuco.setVisible(false);
        this.quanlyphong.setVisible(false);
    }//GEN-LAST:event_jToggleButton4ActionPerformed

    private void jToggleButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton8ActionPerformed
        // TODO add your handling code here:
        this.quanlyphong.setVisible(true);
        this.home.setVisible(false);
        showPhong();
        capNhatSoLieuThongKe();

    }//GEN-LAST:event_jToggleButton8ActionPerformed

    private void jToggleButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton9ActionPerformed
        // TODO add your handling code here:
        this.quanlysinhvien.setVisible(true);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
        showSV();
    }//GEN-LAST:event_jToggleButton9ActionPerformed

    private void jPanel13MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel13MouseExited
        // TODO add your handling code here:

    }//GEN-LAST:event_jPanel13MouseExited

    private void jPanel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseClicked
        // TODO add your handling code here:
        this.sinhvien.setVisible(true);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel12MouseClicked

    private void jPanel13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel13MouseClicked
        // TODO add your handling code here:
        this.chisodien1.setVisible(true);
        this.sinhvien.setVisible(false);

        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel13MouseClicked

    private void jPanel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel14MouseClicked
        // TODO add your handling code here:

        this.capnhatthongtinphong.setVisible(true);
        this.chisodien1.setVisible(false);
        this.sinhvien.setVisible(false);

        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel14MouseClicked

    private void jPanel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel15MouseClicked
        // TODO add your handling code here:

        this.taohoadon.setVisible(true);
        this.capnhatthongtinphong.setVisible(false);
        this.chisodien1.setVisible(false);
        this.sinhvien.setVisible(false);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel15MouseClicked

    private void jPanel19MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel19MouseClicked
        // TODO add your handling code here:

        this.chuyenphong.setVisible(true);
        this.taohoadon.setVisible(false);
        this.capnhatthongtinphong.setVisible(false);
        this.chisodien1.setVisible(false);
        this.sinhvien.setVisible(false);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel19MouseClicked

    private void jPanel20MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel20MouseClicked
        // TODO add your handling code here:
        this.Baocaosuco.setVisible(true);
        this.chuyenphong.setVisible(false);
        this.taohoadon.setVisible(false);
        this.capnhatthongtinphong.setVisible(false);
        this.chisodien1.setVisible(false);
        this.sinhvien.setVisible(false);
        this.TaiKhoan.setVisible(false);
        this.thongke.setVisible(false);
        this.hoadon.setVisible(false);
        this.quanlycongto.setVisible(false);
        this.quanlysinhvien.setVisible(false);
        this.quanlyphong.setVisible(false);
        this.home.setVisible(false);
    }//GEN-LAST:event_jPanel20MouseClicked

    private void cbbGioiTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbGioiTinhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbGioiTinhActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
    String masinhvien = txtMaSV.getText();
    String hoten = txtHoTen.getText();
    String email = txtEmail.getText();
    String sdt = txtSDT.getText();
    String ngaysinh = txtNgaySinh.getText();
    String gioitinh = cbbGioiTinh.getSelectedItem().toString();
    int namhoc = Integer.parseInt(txtNamHoc.getText());
    String diachi = txtDiaChi.getText();
    String nguoilienhe = txtNguoiLH.getText();
    String sdtnguoilienhe = txtSDTNLH.getText();
    String sophong = cbbSoPhong.getSelectedItem().toString();

    // Kiểm tra đầu vào rỗng
    if (masinhvien.isEmpty() || hoten.isEmpty() || email.isEmpty() || sdt.isEmpty() || 
        ngaysinh.isEmpty() || gioitinh.isEmpty() || diachi.isEmpty() || nguoilienhe.isEmpty() || 
        sdtnguoilienhe.isEmpty() || sophong.isEmpty()) {
        throw new Exception("Không được để trống thông tin");
    }

    // Tạo đối tượng SinhVien
    SinhVien sv = new SinhVien(masinhvien, hoten, email, sdt, ngaysinh, gioitinh, namhoc, diachi, nguoilienhe, sdtnguoilienhe, sophong);
    
    // Gọi phương thức chèn sinh viên
    kn_csdl.insertsinhvien(sv);
    
    JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công");
    showSV(); // Giả sử showSV() là phương thức làm mới giao diện
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Năm học phải là số hợp lệ");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, e.getMessage());
}

    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnThemDienNuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemDienNuocActionPerformed
        // TODO add your handling code here:
        try {
            String toanha = this.cbbToaNha2.getSelectedItem().toString();
            int tang = Integer.parseInt(this.cbbTang2.getSelectedItem().toString());
            String sophong = this.cbbSoPhong2.getSelectedItem().toString();
            int thang = Integer.parseInt(this.cbbThang2.getSelectedItem().toString());
            int nam = Integer.parseInt(this.cbbNam2.getSelectedItem().toString());
            int sodiencu = Integer.parseInt(this.txtSoDienCu2.getText());
            int sodienmoi = Integer.parseInt(this.txtSoDienMoi2.getText());
            int sonuoccu = Integer.parseInt(this.txtSoNuocCu2.getText());
            int sonuocmoi = Integer.parseInt(this.txtSoNuocMoi2.getText());
            String thanhtien = this.txtThanhTien2.getText();

            Diennuoc dn = new Diennuoc(toanha, tang, sophong, thang, nam, sodiencu, sodienmoi, sonuoccu, sonuocmoi, thanhtien);
            kn_csdl.insertDienNuoc(dn);
            showDienNuoc();
            JOptionPane.showMessageDialog(this, "Cập Nhật Thành Công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }


    }//GEN-LAST:event_btnThemDienNuocActionPerformed

    private void chbWifiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chbWifiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chbWifiActionPerformed

    private void btnThemPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemPhongActionPerformed
        // TODO add your handling code here:
        try {
            String toanha = this.cbbToaNha3.getSelectedItem().toString();
            String sophong = this.cbbSoPhong3.getSelectedItem().toString();
            int tang = Integer.parseInt(this.cbbTang3.getSelectedItem().toString());
            String trangthai = this.cbbTrangThai3.getSelectedItem().toString();
            int succhua = Integer.parseInt(this.txtSucChua3.getText().toString());
            int giaphong = Integer.parseInt(this.txtGiaPhong3.getText());
            System.out.println("Giá trị tầng chọn: " + this.cbbTang3.getSelectedItem().toString());

            StringBuilder sb = new StringBuilder();

            if (chbWifi.isSelected()) {
                sb.append("Wifi, ");
            }
            if (chbDieuHoa.isSelected()) {
                sb.append("Điều hòa, ");
            }
            if (chbTuLanh.isSelected()) {
                sb.append("Tủ lạnh, ");
            }
            if (chbBanHoc.isSelected()) {
                sb.append("Bàn học, ");
            }

// Xóa dấu phẩy cuối cùng nếu có
            String tiennghi = sb.toString().trim();
            if (tiennghi.endsWith(",")) {
                tiennghi = tiennghi.substring(0, tiennghi.length() - 1);
            }

            Phong p = new Phong(toanha, sophong, tang, trangthai, succhua, giaphong, tiennghi);
            kn_csdl.insertPhong(p);
            showPhong();
            JOptionPane.showMessageDialog(this, "Cập Nhật Thành Công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }


    }//GEN-LAST:event_btnThemPhongActionPerformed

    private void btnXemTruocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemTruocActionPerformed
        // TODO add your handling code here:
        Hoadon form = new Hoadon();
        form.setVisible(true);



    }//GEN-LAST:event_btnXemTruocActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        updateSoLuongSuCo();

        int selectedRow = tb_SuCo.getSelectedRow();
        if (selectedRow != -1) {
            String masv = tb_SuCo.getValueAt(selectedRow, 0).toString();
            String hoten = tb_SuCo.getValueAt(selectedRow, 1).toString();
            String phonghientai = tb_SuCo.getValueAt(selectedRow, 2).toString();
            String trangthai = tb_SuCo.getValueAt(selectedRow, 3).toString();
            String loaisuco = tb_SuCo.getValueAt(selectedRow, 4).toString();
            String nguoiphutrach = tb_SuCo.getValueAt(selectedRow, 5).toString();
            String tensuco = tb_SuCo.getValueAt(selectedRow, 6).toString();
            String mota = tb_SuCo.getValueAt(selectedRow, 7).toString();

            Taoyeucausuco sc = new Taoyeucausuco(
                    this, masv, hoten, phonghientai, trangthai,
                    loaisuco, nguoiphutrach, tensuco, mota
            );

            sc.setMaSV(masv);
            sc.setHoTen(hoten);
            sc.setPhongHienTai(phonghientai);
            sc.setTrangThai(trangthai);
            sc.setLoaiSuCo(loaisuco);
            sc.setNguoiPhuTrach(nguoiphutrach);
            sc.setTenSuCo(tensuco);
            sc.setMoTa(mota);

            sc.setVisible(true);

        }

    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // TODO add your handling code here:
        int option = JOptionPane.showConfirmDialog(this, "Bạn có muốn đăng xuất không ?", "Xác nhận thoát !", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
            new DANGNHAP().setVisible(true);
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void txtSoDienCu2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSoDienCu2KeyReleased
                                              
    String cuStr = txtSoDienCu2.getText().trim();
    String moiStr = txtSoDienMoi2.getText().trim();

    if (!cuStr.isEmpty() && !moiStr.isEmpty()) {
        try {
            int chiSoCu = Integer.parseInt(cuStr);
            int chiSoMoi = Integer.parseInt(moiStr);

            if (chiSoMoi >= chiSoCu) {
                int tieuThu = chiSoMoi - chiSoCu;
                int tienDien = tinhTienDien(tieuThu);

                jLabel90.setText(String.valueOf(tieuThu));
                jLabel92.setText(dinhDangVND(tienDien));
                capNhatTongTienPhong();
            }
        } catch (NumberFormatException ex) {
            jLabel90.setText("0");
            jLabel92.setText("0");
        }
    } else {
        jLabel90.setText("0");
        jLabel92.setText("0");
    }

      // TODO add your handling code here:
    }//GEN-LAST:event_txtSoDienCu2KeyReleased

    private void txtSoDienMoi2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSoDienMoi2KeyReleased
    String cuStr = txtSoDienCu2.getText().trim();
    String moiStr = txtSoDienMoi2.getText().trim();

    if (!cuStr.isEmpty() && !moiStr.isEmpty()) {
        try {
            int chiSoCu = Integer.parseInt(cuStr);
            int chiSoMoi = Integer.parseInt(moiStr);

            if (chiSoMoi >= chiSoCu) {
                int tieuThu = chiSoMoi - chiSoCu;
                int tienDien = tinhTienDien(tieuThu);

                jLabel90.setText(String.valueOf(tieuThu));
                jLabel92.setText(dinhDangVND(tienDien));
                capNhatTongTienPhong();
            }
        } catch (NumberFormatException ex) {
            jLabel90.setText("0");
            jLabel92.setText("0");
        }
    } else {
        jLabel90.setText("0");
        jLabel92.setText("0");
    }


    }//GEN-LAST:event_txtSoDienMoi2KeyReleased

    private void txtSoNuocCu2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSoNuocCu2KeyReleased
        String cuStr = txtSoNuocCu2.getText().trim();
        String moiStr = txtSoNuocMoi2.getText().trim();

        if (!cuStr.isEmpty() && !moiStr.isEmpty()) {
            try {
                int chiSoCu1 = Integer.parseInt(cuStr);
                int chiSoMoi1 = Integer.parseInt(moiStr);

                if (chiSoMoi1 >= chiSoCu1) {
                    int tieuThu1 = chiSoMoi1 - chiSoCu1;
                    jLabel96.setText(tieuThu1 + "");
                    jLabel98.setText(dinhDangVND(tieuThu1 * 35000));
                    capNhatTongTienPhong();
                }
            } catch (NumberFormatException ex) {
                jLabel96.setText("0");
                jLabel98.setText("0");
            }
        } else {
            jLabel96.setText("0");
            jLabel98.setText("0");
        }      // TODO add your handling code here:
    }//GEN-LAST:event_txtSoNuocCu2KeyReleased

    private void txtSoNuocMoi2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSoNuocMoi2KeyReleased
        String cuStr = txtSoNuocCu2.getText().trim();
        String moiStr = txtSoNuocMoi2.getText().trim();

        if (!cuStr.isEmpty() && !moiStr.isEmpty()) {
            try {
                int chiSoCu1 = Integer.parseInt(cuStr);
                int chiSoMoi1 = Integer.parseInt(moiStr);

                if (chiSoMoi1 >= chiSoCu1) {
                    int tieuThu1 = chiSoMoi1 - chiSoCu1;
                    jLabel96.setText(tieuThu1 + "");
                    jLabel98.setText(dinhDangVND(tieuThu1 * 35000));
                    capNhatTongTienPhong();
                } else {
                    jLabel96.setText("0");
                    jLabel98.setText("0");
                }
            } catch (NumberFormatException ex) {
                // Nếu nhập sai định dạng (không phải số)
                jLabel96.setText("0");
                jLabel98.setText("0");
            }
        } else {
            // Nếu một trong hai ô bị trống
            jLabel96.setText("0");
            jLabel98.setText("0");
        }// TODO add your handling code here:
    }//GEN-LAST:event_txtSoNuocMoi2KeyReleased

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        String input = txtTimKiemPhong.getText();
        if (input.length() > 0) {
            pList = kn_csdl.findByPhong(input);
            DefaultTableModel model3 = (DefaultTableModel) tb_Phong.getModel();
            model3.setRowCount(0);
            for (Phong p : pList) {
                model3.addRow(new Object[]{model3.getRowCount() + 1,
                    p.getToanha(),
                    p.getSophong(),
                    p.getTang(),
                    p.getTrangthai(),
                    p.getSucchua(),
                    p.getGiaphong(),
                    p.getTiennghi()

                });
            }

        }


    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        // TODO add your handling code here:
        int selectedRow = tb_Phong.getSelectedRow();
        if (selectedRow != -1) {
            String maphong = tb_Phong.getValueAt(selectedRow, 0).toString();
            String toanha = tb_Phong.getValueAt(selectedRow, 1).toString();
            String sophong = tb_Phong.getValueAt(selectedRow, 2).toString();
            String tang = tb_Phong.getValueAt(selectedRow, 3).toString();
            String trangthai = tb_Phong.getValueAt(selectedRow, 4).toString();
            String succhua = tb_Phong.getValueAt(selectedRow, 5).toString();
            String giaphong = tb_Phong.getValueAt(selectedRow, 6).toString();
            String tiennghi = tb_Phong.getValueAt(selectedRow, 7).toString();

            suaqlkytuc sua = new suaqlkytuc(this, maphong, toanha, sophong, tang, trangthai, succhua, giaphong, tiennghi);
            sua.setMaPhong(maphong);
            sua.setToaNha(toanha);
            sua.setSoPhong(sophong);
            sua.setTang(tang);
            sua.setTrangThai(trangthai);
            sua.setSucChua(succhua);
            sua.setGiaPhong(giaphong);
            sua.setTienNghi(tiennghi);

            sua.setVisible(true);
            sua.setAlwaysOnTop(true);
            sua.toFront();

        }
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        // TODO add your handling code here:
        int selectedRow = tb_SinhVien.getSelectedRow();
        if (selectedRow != -1) {
            String masv = tb_SinhVien.getValueAt(selectedRow, 0).toString();
            String hoten = tb_SinhVien.getValueAt(selectedRow, 1).toString();
            String email = tb_SinhVien.getValueAt(selectedRow, 2).toString();
            String sdt = tb_SinhVien.getValueAt(selectedRow, 3).toString();
            String ngaysinh = tb_SinhVien.getValueAt(selectedRow, 4).toString();
            String gioitinh = tb_SinhVien.getValueAt(selectedRow, 5).toString();
            String namhoc = tb_SinhVien.getValueAt(selectedRow, 6).toString();
            String diachi = tb_SinhVien.getValueAt(selectedRow, 7).toString();
            String nlh = tb_SinhVien.getValueAt(selectedRow, 8).toString();
            String sdtnlh = tb_SinhVien.getValueAt(selectedRow, 9).toString();
            String sophong = tb_SinhVien.getValueAt(selectedRow, 10).toString();

            Suasinhvien sua = new Suasinhvien(this);
            sua.setMaSV(masv);
            sua.setHoTen(hoten);
            sua.setEmail(email);
            sua.setSdt(sdt);
            sua.setNgaySinh(ngaysinh);
            sua.setGioiTinh(gioitinh);
            sua.setNamHoc(namhoc);
            sua.setDiaChi(diachi);
            sua.setNLH(nlh);
            sua.setSdtNLH(sdtnlh);
            sua.setSoPhong(sophong);

            sua.setVisible(true);

        }

    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        // TODO add your handling code here:
        String input = txtTimKiemDN.getText();
        if (input.length() > 0) {
            dnList = kn_csdl.findByDienNuoc(input);
            DefaultTableModel model2 = (DefaultTableModel) tb_DienNuoc.getModel();
            model2.setRowCount(0);
            for (Diennuoc sv : dnList) {
                model2.addRow(new Object[]{
                    sv.getToanha(),
                    sv.getTang(),
                    sv.getSophong(),
                    sv.getThang(),
                    sv.getNam(),
                    sv.getSodiencu(),
                    sv.getSodienmoi(),
                    sv.getSonuoccu(),
                    sv.getSonuocmoi(),
                    sv.getThanhtien()

                });
            }

        }


    }//GEN-LAST:event_jButton14ActionPerformed

    private void cbbSoPhongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbSoPhongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbSoPhongActionPerformed

    private void tb_SinhVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tb_SinhVienMouseClicked
        // TODO add your handling code here:
        int selectedRow = tb_SinhVien.getSelectedRow();
        if (selectedRow != -1) {
            String masv = tb_SinhVien.getValueAt(selectedRow, 0).toString();
            String hoten = tb_SinhVien.getValueAt(selectedRow, 1).toString();
            String email = tb_SinhVien.getValueAt(selectedRow, 2).toString();
            String sdt = tb_SinhVien.getValueAt(selectedRow, 3).toString();
            String ngaysinh = tb_SinhVien.getValueAt(selectedRow, 4).toString();
            String gioitinh = tb_SinhVien.getValueAt(selectedRow, 5).toString();
            String namhoc = tb_SinhVien.getValueAt(selectedRow, 6).toString();
            String diachi = tb_SinhVien.getValueAt(selectedRow, 7).toString();
            String nlh = tb_SinhVien.getValueAt(selectedRow, 8).toString();
            String sdtnlh = tb_SinhVien.getValueAt(selectedRow, 9).toString();
            String sophong = tb_SinhVien.getValueAt(selectedRow, 10).toString();

            Suasinhvien sua = new Suasinhvien();
            sua.setMaSV(masv);
            sua.setHoTen(hoten);
            sua.setEmail(email);
            sua.setSdt(sdt);
            sua.setNgaySinh(ngaysinh);
            sua.setGioiTinh(gioitinh);
            sua.setNamHoc(namhoc);
            sua.setDiaChi(diachi);
            sua.setNLH(nlh);
            sua.setSdtNLH(sdtnlh);
            sua.setSoPhong(sophong);

        }
    }//GEN-LAST:event_tb_SinhVienMouseClicked

    private void cbbToaNha2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbToaNha2ActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_cbbToaNha2ActionPerformed

    private void cbbTang2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbTang2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbTang2ActionPerformed

    private void cbbSoPhong2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbSoPhong2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbSoPhong2ActionPerformed

    private void cbbThang2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbThang2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbThang2ActionPerformed

    private void cbbNam2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbNam2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbNam2ActionPerformed

    private void cbbSoPhong4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbSoPhong4ActionPerformed
        // TODO add your handling code here:


    }//GEN-LAST:event_cbbSoPhong4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        GopY form = new GopY();
        form.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btnXemTruoc1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXemTruoc1ActionPerformed
        // TODO add your handling code here:
        try {
            int maphong = Integer.parseInt(this.txtMaPhong4.getText());
            String sophong = this.cbbSoPhong4.getSelectedItem().toString();
            String masinhvien = this.txtMaSV4.getText().toString();
            String hoten = this.cbbHoTen4.getSelectedItem().toString();
            int thang = Integer.parseInt(this.cbbThang4.getSelectedItem().toString());
            int nam = Integer.parseInt(this.cbbNam4.getSelectedItem().toString());
            String trangthai = this.cbbTrangThai4.getSelectedItem().toString();
            String hanthanhtoan = this.cbbHanThanhToan4.getSelectedItem().toString();

            double tiennha = Integer.parseInt(this.txtTienNha4.getText());
            double tiendiennuoc = Integer.parseInt(this.txtTienDienNuoc4.getText());
            double thanhtien = Integer.parseInt(this.txtThanhTien4.getText());

            HoaDonn hd = new HoaDonn(maphong, sophong, masinhvien, hoten, thang, nam, trangthai, hanthanhtoan, tiennha, tiendiennuoc, thanhtien);
            kn_csdl.insertHoaDon(hd);

            JOptionPane.showMessageDialog(this, "Cập Nhật Thành Công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }//GEN-LAST:event_btnXemTruoc1ActionPerformed

    private void jToggleButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton11ActionPerformed
        // TODO add your handling code here:
        String input = txtTimKiem1.getText().trim();
        DefaultTableModel model1 = (DefaultTableModel) tb_SinhVien.getModel();
        svList = kn_csdl.findAll();
        model1.setRowCount(0);
        if (input.length() > 0) {
            // Xác định xem input là mã sinh viên hay họ tên (giả định mã thường là chuỗi số hoặc ký tự cố định)
            String masinhvien = "";
            String hoten = "";
            if (input.matches("\\d+")) { // Nếu toàn số, coi là mã sinh viên
                masinhvien = input;
            } else {
                hoten = input; // Nếu có chữ, coi là họ tên
            }
            svList = kn_csdl.findBysinhvien(masinhvien, hoten);
            model1.setRowCount(0);

            for (SinhVien sv : svList) {
                model1.addRow(new Object[]{
                    sv.getMasinhvien(),
                    sv.getHoten(),
                    sv.getEmail(),
                    sv.getSdt(),
                    sv.getNgaysinh(),
                    sv.getGioitinh(),
                    sv.getNamhoc(),
                    sv.getDiachi(),
                    sv.getNguoilienhe(),
                    sv.getSdtnguoilienhe(),
                    sv.getSophong()
                });
            }
        }
    }//GEN-LAST:event_jToggleButton11ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        moDialogLoc();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        dispose();
        
        new GIAODIEN().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        // TODO add your handling code here:
dispose();
        
        new GIAODIEN().setVisible(true);
    }//GEN-LAST:event_jToggleButton1ActionPerformed

    private void jToggleButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton5ActionPerformed
        dispose();
        
        new GIAODIEN().setVisible(true);
    }//GEN-LAST:event_jToggleButton5ActionPerformed

    private void jToggleButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton10ActionPerformed
       dispose();
        
        new GIAODIEN().setVisible(true);

    }//GEN-LAST:event_jToggleButton10ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
showDienNuoc();
        // Tạo JDialog popup
        JDialog dialog = new JDialog(this, "Lọc dữ liệu", true);
        dialog.setSize(300, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));

        // ComboBox lọc
        JComboBox<String> cbToaNha = new JComboBox<>(new String[]{"", "A", "B", "C"});
        JComboBox<String> cbSoPhong = new JComboBox<>(new String[]{"", "A101", "A102", "A103", "A104", "A105",
            "A201", "A202", "A203", "A204", "A205",
            "A301", "A302", "A303", "A304", "A305",
            "B101", "B102", "B103", "B104", "B105",
            "B201", "B202", "B203", "B204", "B205",
            "B301", "B302", "B303", "B304", "B305",
            "C101", "C102", "C103", "C104", "C105",
            "C201", "C202", "C203", "C204", "C205",
            "C301", "C302", "C303", "C304", "C305"});
        JComboBox<String> cbThang = new JComboBox<>(new String[]{"", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"});
        JComboBox<String> cbNam = new JComboBox<>(new String[]{"", "2025", "2024"});

        // Nút OK & Hủy
        JButton btnOK = new JButton("Lọc");
        JButton btnCancel = new JButton("Hủy");

        // Thêm vào dialog
        dialog.add(new JLabel("Tòa nhà:"));
        dialog.add(cbToaNha);

        dialog.add(new JLabel("Số phòng:"));
        dialog.add(cbSoPhong);

        dialog.add(new JLabel("Tháng:"));
        dialog.add(cbThang);

        dialog.add(new JLabel("Năm:"));
        dialog.add(cbNam);

        dialog.add(btnOK);
        dialog.add(btnCancel);

        // Xử lý nút Hủy
        btnCancel.addActionListener(e -> dialog.dispose());
        // Xử lý nút OK (lọc dữ liệu)
        btnOK.addActionListener(e -> {
            String toaNha = cbToaNha.getSelectedItem().toString().trim();
            String soPhong = cbSoPhong.getSelectedItem().toString().trim();
            String thang = cbThang.getSelectedItem().toString().trim();
            String nam = cbNam.getSelectedItem().toString().trim();

            DefaultTableModel modelGoc = (DefaultTableModel) tb_DienNuoc.getModel();
            DefaultTableModel modelLoc = new DefaultTableModel();

            // Copy cấu trúc cột
            for (int i = 0; i < modelGoc.getColumnCount(); i++) {
                modelLoc.addColumn(modelGoc.getColumnName(i));
            }

            // Lọc dòng
            for (int i = 0; i < modelGoc.getRowCount(); i++) {
                String colToaNha = modelGoc.getValueAt(i, 0).toString();
                String colSoPhong = modelGoc.getValueAt(i, 2).toString();
                String colThang = modelGoc.getValueAt(i, 3).toString();
                String colNam = modelGoc.getValueAt(i, 4).toString();

                boolean match = true;

                if (!toaNha.isEmpty() && !colToaNha.equalsIgnoreCase(toaNha)) {
                    match = false;
                }
                if (!soPhong.isEmpty() && !colSoPhong.equalsIgnoreCase(soPhong)) {
                    match = false;
                }
                if (!thang.isEmpty() && !colThang.equals(thang)) {
                    match = false;
                }
                if (!nam.isEmpty() && !colNam.equals(nam)) {
                    match = false;
                }

                if (match) {
                    Vector<Object> row = new Vector<>();
                    for (int j = 0; j < modelGoc.getColumnCount(); j++) {
                        row.add(modelGoc.getValueAt(i, j));
                    }
                    modelLoc.addRow(row);
                }
            }

            // Cập nhật bảng
            tb_DienNuoc.setModel(modelLoc);
            dialog.dispose();
        });

        dialog.setVisible(true);


    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        showDienNuoc();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btnLoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoxActionPerformed
        // TODO add your handling code here:

        // Tạo JDialog popup
        showPhong();
        JDialog dialog = new JDialog(this, "Lọc dữ liệu phòng", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        // Sử dụng GridBagLayout cho bố cục chính
        GridBagLayout gridBagLayout = new GridBagLayout();
        dialog.setLayout(gridBagLayout);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Khoảng cách giữa các thành phần
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Các combobox lọc
        JComboBox<String> cbToaNha = new JComboBox<>(new String[]{"", "A", "B", "C"});
        JComboBox<String> cbSoPhong = new JComboBox<>(new String[]{"",
            "A101", "A102", "A103", "A104", "A105",
            "A201", "A202", "A203", "A204", "A205",
            "A301", "A302", "A303", "A304", "A305",
            "B101", "B102", "B103", "B104", "B105",
            "B201", "B202", "B203", "B204", "B205",
            "B301", "B302", "B303", "B304", "B305",
            "C101", "C102", "C103", "C104", "C105",
            "C201", "C202", "C203", "C204", "C205",
            "C301", "C302", "C303", "C304", "C305"});
        JComboBox<String> cbTang = new JComboBox<>(new String[]{"", "1", "2", "3"});
        JComboBox<String> cbTrangThai = new JComboBox<>(new String[]{"", "Còn trống", "Có người ở"});
        JComboBox<String> cbSucChua = new JComboBox<>(new String[]{"", "2", "4", "6"});

        // Panel chứa các checkbox tiện nghi
        JPanel panelTienNghi = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        JCheckBox chkWifi = new JCheckBox("Wifi");
        JCheckBox chkDieuHoa = new JCheckBox("Điều hòa");
        JCheckBox chkBanHoc = new JCheckBox("Bàn học");
        JCheckBox chkTuLanh = new JCheckBox("Tủ lạnh");
        panelTienNghi.add(chkWifi);
        panelTienNghi.add(chkDieuHoa);
        panelTienNghi.add(chkBanHoc);
        panelTienNghi.add(chkTuLanh);

        // Nút OK và Cancel
        JButton btnOK = new JButton("Lọc");
        JButton btnCancel = new JButton("Hủy");

        // Panel chứa nút OK và Cancel
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        panelButtons.add(btnOK);
        panelButtons.add(btnCancel);

        // Thêm các thành phần vào dialog với GridBagConstraints
        gbc.gridx = 0;
        gbc.gridy = 0;
        dialog.add(new JLabel("Tòa nhà:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        dialog.add(cbToaNha, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        dialog.add(new JLabel("Số phòng:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        dialog.add(cbSoPhong, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        dialog.add(new JLabel("Tầng:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 2;
        dialog.add(cbTang, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        dialog.add(new JLabel("Trạng thái:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 3;
        dialog.add(cbTrangThai, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        dialog.add(new JLabel("Sức chứa:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 4;
        dialog.add(cbSucChua, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        dialog.add(new JLabel("Tiện nghi:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        dialog.add(panelTienNghi, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2; // Nút chiếm 2 cột
        gbc.anchor = GridBagConstraints.CENTER;
        dialog.add(panelButtons, gbc);

        // Nút Hủy
        btnCancel.addActionListener(e -> dialog.dispose());

        // Nút Lọc
        btnOK.addActionListener(e -> {
            String toaNha = cbToaNha.getSelectedItem().toString().trim();
            String soPhong = cbSoPhong.getSelectedItem().toString().trim();
            String tang = cbTang.getSelectedItem().toString().trim();
            String trangThai = cbTrangThai.getSelectedItem().toString().trim();
            String sucChua = cbSucChua.getSelectedItem().toString().trim();

            // Lấy trạng thái các checkbox tiện nghi
            boolean isWifiSelected = chkWifi.isSelected();
            boolean isDieuHoaSelected = chkDieuHoa.isSelected();
            boolean isBanHocSelected = chkBanHoc.isSelected();
            boolean isTuLanhSelected = chkTuLanh.isSelected();

            DefaultTableModel modelGoc = (DefaultTableModel) tb_Phong.getModel();
            DefaultTableModel modelLoc = new DefaultTableModel();

            // Sao chép cột
            for (int i = 0; i < modelGoc.getColumnCount(); i++) {
                modelLoc.addColumn(modelGoc.getColumnName(i));
            }

            for (int i = 0; i < modelGoc.getRowCount(); i++) {
                String colToaNha = modelGoc.getValueAt(i, 1).toString();
                String colSoPhong = modelGoc.getValueAt(i, 2).toString();
                String colTang = modelGoc.getValueAt(i, 3).toString();
                String colTrangThai = modelGoc.getValueAt(i, 4).toString();
                String colSucChua = modelGoc.getValueAt(i, 5).toString();
                String colTienNghi = modelGoc.getValueAt(i, 7).toString().toLowerCase();

                boolean match = true;
                if (!toaNha.isEmpty() && !colToaNha.equalsIgnoreCase(toaNha)) {
                    match = false;
                }
                if (!soPhong.isEmpty() && !colSoPhong.equalsIgnoreCase(soPhong)) {
                    match = false;
                }
                if (!tang.isEmpty() && !colTang.equals(tang)) {
                    match = false;
                }
                if (!trangThai.isEmpty() && !colTrangThai.equalsIgnoreCase(trangThai)) {
                    match = false;
                }
                if (!sucChua.isEmpty() && !colSucChua.equals(sucChua)) {
                    match = false;
                }

                // Kiểm tra tiện nghi: phải chứa tất cả tiện nghi được chọn
                if (match && (isWifiSelected || isDieuHoaSelected || isBanHocSelected || isTuLanhSelected)) {
                    if (isWifiSelected && !colTienNghi.contains("wifi")) {
                        match = false;
                    }
                    if (isDieuHoaSelected && !colTienNghi.contains("điều hòa")) {
                        match = false;
                    }
                    if (isBanHocSelected && !colTienNghi.contains("bàn học")) {
                        match = false;
                    }
                    if (isTuLanhSelected && !colTienNghi.contains("tủ lạnh")) {
                        match = false;
                    }
                }

                if (match) {
                    Vector<Object> row = new Vector<>();
                    for (int j = 0; j < modelGoc.getColumnCount(); j++) {
                        row.add(modelGoc.getValueAt(i, j));
                    }
                    modelLoc.addRow(row);
                }
            }

            tb_Phong.setModel(modelLoc);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }//GEN-LAST:event_btnLoxActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // TODO add your handling code here:
        int selectrow = tb_Phong.getSelectedRow();
        if (selectrow != -1) {
            Phong p = pList.get(selectrow);
            int option = JOptionPane.showConfirmDialog(this, "Bạn có muốn xóa phòng này không ?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                kn_csdl.deletephong(p.getSophong());
                showPhong();
            }
        }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:

        showPhong();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        // TODO add your handling code here:
        String input = txtTimKiem6.getText().trim();
        DefaultTableModel model6 = (DefaultTableModel) tb_SuCo.getModel();
        scList = kn_csdl.findAll6();
        model6.setRowCount(0);

        if (input.length() > 0) {
            // Xác định xem input là mã sinh viên hay họ tên (giả định mã thường là chuỗi số hoặc ký tự cố định)
            String masinhvien = "";
            String hoten = "";
            if (input.matches("\\d+")) { // Nếu toàn số, coi là mã sinh viên
                masinhvien = input;
            } else {
                hoten = input; // Nếu có chữ, coi là họ tên
            }

            scList = kn_csdl.findBySuCo(masinhvien, hoten);
            model6.setRowCount(0);

            for (SuCo sc : scList) {
                model6.addRow(new Object[]{
                    sc.getMasinhvien(),
                    sc.getHoten(),
                    sc.getPhonghientai(),
                    sc.getTrangthai(),
                    sc.getLoaisuco(),
                    sc.getNguoiphutrach(),
                    sc.getTensuco(),
                    sc.getMota()

                });
            }
        }
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed
        // TODO add your handling code here:
        String input = txtTimKiem5.getText().trim();
        DefaultTableModel model5 = (DefaultTableModel) tb_ChuyenPhong.getModel();
        cpList = kn_csdl.findAll5();
        model5.setRowCount(0);

        if (input.length() > 0) {
            // Xác định xem input là mã sinh viên hay họ tên (giả định mã thường là chuỗi số hoặc ký tự cố định)
            String masinhvien = "";
            String hoten = "";
            if (input.matches("\\d+")) { // Nếu toàn số, coi là mã sinh viên
                masinhvien = input;
            } else {
                hoten = input; // Nếu có chữ, coi là họ tên
            }

            cpList = kn_csdl.findByChuyenPhong(masinhvien, hoten);
            model5.setRowCount(0);

            for (ChuyenPhong cp : cpList) {
                model5.addRow(new Object[]{
                    cp.getMasinhvien(),
                    cp.getHoten(),
                    cp.getPhonghientai(),
                    cp.getPhongmoi(),
                    cp.getLoaiyeucau(),
                    cp.getNgaythuchien(),
                    cp.getTrangthai(),
                    cp.getGhichu()

                });
            }
        }
    }//GEN-LAST:event_jButton18ActionPerformed

    private void jButton20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton20ActionPerformed
        // TODO add your handling code here:
        int selectedRow = tb_ChuyenPhong.getSelectedRow();
        if (selectedRow != -1) {
            String masv = tb_ChuyenPhong.getValueAt(selectedRow, 0).toString();
            String hoten = tb_ChuyenPhong.getValueAt(selectedRow, 1).toString();
            String phonghientai = tb_ChuyenPhong.getValueAt(selectedRow, 2).toString();
            String phongmoi = tb_ChuyenPhong.getValueAt(selectedRow, 3).toString();
            String loaiyeucau = tb_ChuyenPhong.getValueAt(selectedRow, 4).toString();
            String ngaythuchien = tb_ChuyenPhong.getValueAt(selectedRow, 5).toString();
            String trangthai = tb_ChuyenPhong.getValueAt(selectedRow, 6).toString();
            String ghichu = tb_ChuyenPhong.getValueAt(selectedRow, 7).toString();

            Taoyeucauchuyenphong yc = new Taoyeucauchuyenphong(
                    this, masv, hoten, phonghientai, phongmoi,
                    loaiyeucau, ngaythuchien, trangthai, ghichu
            );

            yc.setMaSV(masv);
            yc.setHoTen(hoten);
            yc.setPhongHienTai(phonghientai);
            yc.setPhongMoi(phongmoi);
            yc.setLoaiYeuCau(loaiyeucau);
            yc.setNgayThucHien(ngaythuchien);
            yc.setTrangThai(trangthai);
            yc.setGhiChu(ghichu);

            yc.setVisible(true);

        }
    }//GEN-LAST:event_jButton20ActionPerformed

    private void btnLocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocActionPerformed
        // TODO add your handling code here:
        showChuyenPhong();
        // Tạo dialog đơn giản
        JDialog dialog = new JDialog((JFrame) null, "Lọc yêu cầu", true);
        dialog.setSize(400, 200);
        dialog.setLayout(new GridLayout(3, 2, 10, 10));
        dialog.setLocationRelativeTo(null);

        // Tạo các thành phần giao diện
        JLabel lblLoai = new JLabel("Loại yêu cầu:");
        JComboBox<String> cbbLoai = new JComboBox<>(new String[]{"Tất cả", "Chuyển phòng", "Trả phòng"});

        JLabel lblTrangThai = new JLabel("Trạng thái:");
        JComboBox<String> cbbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Chờ duyệt", "Đã duyệt", "Hoàn thành"});

        JButton btnOK = new JButton("OK");
        JButton btnCancel = new JButton("Hủy");

        // Thêm thành phần vào dialog
        dialog.add(lblLoai);
        dialog.add(cbbLoai);
        dialog.add(lblTrangThai);
        dialog.add(cbbTrangThai);
        dialog.add(btnOK);
        dialog.add(btnCancel);

        // Xử lý sự kiện
        btnOK.addActionListener(e -> {
            String loaiYeuCau = cbbLoai.getSelectedItem().toString();
            String trangThai = cbbTrangThai.getSelectedItem().toString();

            DefaultTableModel model = (DefaultTableModel) tb_ChuyenPhong.getModel();
            TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
            tb_ChuyenPhong.setRowSorter(sorter);

            List<RowFilter<Object, Object>> filters = new ArrayList<>();

            if (!loaiYeuCau.equals("Tất cả")) {
                filters.add(RowFilter.regexFilter("(?i)" + loaiYeuCau, 4)); // Cột 4: loại yêu cầu
            }

            if (!trangThai.equals("Tất cả")) {
                filters.add(RowFilter.regexFilter("(?i)" + trangThai, 6)); // Cột 6: trạng thái
            }

            if (filters.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(RowFilter.andFilter(filters));
            }

            dialog.dispose(); // Đóng dialog sau khi lọc
        });

        btnCancel.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true); // Hiển thị dialog}

    }//GEN-LAST:event_btnLocActionPerformed

    private void btnLoc2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoc2ActionPerformed
        // TODO add your handling code here:
        showSuCo();
        JDialog dialog = new JDialog((JFrame) null, "Lọc sự cố", true);
        dialog.setSize(400, 200);
        dialog.setLayout(new GridLayout(3, 2, 10, 10));
        dialog.setLocationRelativeTo(null);

        // Các thành phần giao diện
        JLabel lblLoai = new JLabel("Loại sự cố:");
        JComboBox<String> cbbLoai = new JComboBox<>(new String[]{"Tất cả", "Kiểm Tra", "Sửa chữa", "Thay thế"});

        JLabel lblTrangThai = new JLabel("Trạng thái:");
        JComboBox<String> cbbTrangThai = new JComboBox<>(new String[]{"Tất cả", "Chờ xử lý", "Đang xử lý", "Hoàn thành"});

        JButton btnOK = new JButton("OK");
        JButton btnCancel = new JButton("Hủy");

        // Thêm thành phần vào dialog
        dialog.add(lblLoai);
        dialog.add(cbbLoai);
        dialog.add(lblTrangThai);
        dialog.add(cbbTrangThai);
        dialog.add(btnOK);
        dialog.add(btnCancel);

        // Xử lý nút OK
        btnOK.addActionListener(ev -> {
            String loaiSuCo = cbbLoai.getSelectedItem().toString();
            String trangThai = cbbTrangThai.getSelectedItem().toString();

            DefaultTableModel model = (DefaultTableModel) tb_SuCo.getModel();
            TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
            tb_SuCo.setRowSorter(sorter);

            List<RowFilter<Object, Object>> filters = new ArrayList<>();

            if (!loaiSuCo.equals("Tất cả")) {
                filters.add(RowFilter.regexFilter("(?i)" + loaiSuCo, 4)); // Cột 4: Loại sự cố
            }

            if (!trangThai.equals("Tất cả")) {
                filters.add(RowFilter.regexFilter("(?i)" + trangThai, 3)); // Cột 3: Trạng thái
            }

            if (filters.isEmpty()) {
                sorter.setRowFilter(null); // Hiển thị tất cả nếu không chọn gì
            } else {
                sorter.setRowFilter(RowFilter.andFilter(filters));
            }

            dialog.dispose(); // Đóng dialog
        });

        // Nút hủy
        btnCancel.addActionListener(ev -> dialog.dispose());

        // Hiển thị dialog
        dialog.setVisible(true);

    }//GEN-LAST:event_btnLoc2ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        tb_SuCo.setRowSorter(null); // Xóa tất cả filter
        showSuCo(); // Gọi lại bảng
        updateSoLuongSuCo();

    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        // TODO add your handling code here:
        showChuyenPhong();
        capNhatSoLieuChuyenPhong2();
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        // TODO add your handling code here:
        Taoyeucauchuyenphong2 formNhap = new Taoyeucauchuyenphong2(this);
        formNhap.setVisible(true);

    }//GEN-LAST:event_jButton17ActionPerformed

    private void jButton19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton19ActionPerformed
        // TODO add your handling code here:
        Taoyeucausuco2 formNhap1 = new Taoyeucausuco2(this);
        formNhap1.setVisible(true);
    }//GEN-LAST:event_jButton19ActionPerformed

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton21ActionPerformed
        // TODO add your handling code here:
        int selectrow = tb_SinhVien.getSelectedRow();
        if (selectrow != -1) {
            SinhVien sv = svList.get(selectrow);
            int option = JOptionPane.showConfirmDialog(this, "BAN CO MUON XOA HOC SINH NAY KHONG ?", "XAC NHAN XOA", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                kn_csdl.deletesinhvien(sv.getMasinhvien());
                showSV();
            }
        }
    }//GEN-LAST:event_jButton21ActionPerformed

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton22ActionPerformed
        // TODO add your handling code here:
        int selectrow = tb_DienNuoc.getSelectedRow();
        if (selectrow != -1) {
            Diennuoc dn = dnList.get(selectrow);
            int option = JOptionPane.showConfirmDialog(this, "BAN CO MUON XOA Hồ SƠ NAY KHONG ?", "XAC NHAN XOA", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                kn_csdl.deleteDienNuoc(dn.getSophong());
                showDienNuoc();
            }
        }
    }//GEN-LAST:event_jButton22ActionPerformed

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton23ActionPerformed
        // TODO add your handling code here:
        int selectrow = tb_ChuyenPhong.getSelectedRow();
        if (selectrow != -1) {
            ChuyenPhong cp = cpList.get(selectrow);
            int option = JOptionPane.showConfirmDialog(this, "BAN CO MUON XOA YEU CAu NAY KHONG ?", "XAC NHAN XOA", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                kn_csdl.deleteChuyenPhong(cp.getMasinhvien());
                showChuyenPhong();
            }
        }
    }//GEN-LAST:event_jButton23ActionPerformed

    private void jButton27ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton27ActionPerformed
        // TODO add your handling code here:
        showSV();
    }//GEN-LAST:event_jButton27ActionPerformed

    private void jButton26ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton26ActionPerformed
        // TODO add your handling code here:
        int row = tb_HoaDon.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một hóa đơn để xóa!");
            return;
        }

        int mahoadon = Integer.parseInt(tb_HoaDon.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa hóa đơn này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            kn_csdl.deleteHoaDon(mahoadon);
            showHoaDon(); // refresh bảng sau khi xóa
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
        }
    }//GEN-LAST:event_jButton26ActionPerformed

    private void jButton25ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton25ActionPerformed
        // TODO add your handling code here:
        showHoaDon();
    }//GEN-LAST:event_jButton25ActionPerformed

    private void jButton24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton24ActionPerformed
        // TODO add your handling code here:
        // Panel chứa các thành phần lọc
        
        JDialog dialog = new JDialog(this, "Lọc hóa đơn", true);
        dialog.setSize(300, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));

        // ComboBox chọn tháng, năm, trạng thái
        JComboBox<String> cbThang = new JComboBox<>(new String[]{"", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"});
        JComboBox<String> cbNam = new JComboBox<>(new String[]{"", "2022", "2023", "2024", "2025"});
        JComboBox<String> cbTrangThai = new JComboBox<>(new String[]{"", "Đã thanh toán", "Chờ thanh toán", "Quá hạn"});

        JButton btnOk = new JButton("Lọc");
        JButton btnCancel = new JButton("Hủy");

        dialog.add(new JLabel("Tháng:"));
        dialog.add(cbThang);
        dialog.add(new JLabel("Năm:"));
        dialog.add(cbNam);
        dialog.add(new JLabel("Trạng thái:"));
        dialog.add(cbTrangThai);
        dialog.add(btnOk);
        dialog.add(btnCancel);

        btnCancel.addActionListener(e -> dialog.dispose());

        btnOk.addActionListener(e -> {
            String thang = cbThang.getSelectedItem().toString().trim();
            String nam = cbNam.getSelectedItem().toString().trim();
            String trangThai = cbTrangThai.getSelectedItem().toString().trim();

            DefaultTableModel modelGoc = (DefaultTableModel) tb_HoaDon.getModel();
            DefaultTableModel modelLoc = new DefaultTableModel();

            // Copy cột
            for (int i = 0; i < modelGoc.getColumnCount(); i++) {
                modelLoc.addColumn(modelGoc.getColumnName(i));
            }

            // Lọc từng dòng
            for (int i = 0; i < modelGoc.getRowCount(); i++) {
                String colThang = modelGoc.getValueAt(i, 5).toString();
                String colNam = modelGoc.getValueAt(i, 6).toString();
                String colTrangThai = modelGoc.getValueAt(i, 7).toString();

                boolean match = true;
                if (!thang.isEmpty() && !colThang.equals(thang)) {
                    match = false;
                }
                if (!nam.isEmpty() && !colNam.equals(nam)) {
                    match = false;
                }
                if (!trangThai.isEmpty() && !colTrangThai.equalsIgnoreCase(trangThai)) {
                    match = false;
                }

                if (match) {
                    Vector<Object> row = new Vector<>();
                    for (int j = 0; j < modelGoc.getColumnCount(); j++) {
                        row.add(modelGoc.getValueAt(i, j));
                    }
                    modelLoc.addRow(row);
                }
            }

            tb_HoaDon.setModel(modelLoc);
            dialog.dispose();
        });

        dialog.setVisible(true);
    }//GEN-LAST:event_jButton24ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        // TODO add your handling code here:
        String input = txtTimKiemHD.getText();
        if (input.length() > 0) {
            hdList = kn_csdl.findByHoaDon(input);
            DefaultTableModel model2 = (DefaultTableModel) tb_HoaDon.getModel();
            model2.setRowCount(0);
            for (HoaDonn hd : hdList) {
                model2.addRow(new Object[]{
                    hd.getMahoadon(),
                    hd.getMaphong(),
                    hd.getSophong(),
                    hd.getMasv(),
                    hd.getHoten(),
                    hd.getThang(),
                    hd.getNam(),
                    hd.getTrangthai(),
                    hd.getHanthanhtoan(),
                    hd.getTiennha(),
                    hd.getTiendiennuoc(),
                    hd.getThanhtien()
                });
            }

        }
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton29ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton29ActionPerformed
        // TODO add your handling code here:
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(null);

        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String path = file.getAbsolutePath();
            if (!path.endsWith(".csv")) {
                path += ".csv";
            }

            exportToCSV(tb_HoaDon, path); // Gọi hàm con đã viết
        }
    }//GEN-LAST:event_jButton29ActionPerformed

    private void jLabel17MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel17MouseClicked
        GopY form = new GopY();
        form.setVisible(true);
    }//GEN-LAST:event_jLabel17MouseClicked

    private void txtTimKiemDNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemDNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemDNActionPerformed
 // Hàm tạo ô (cell) với nội dung và font


    private void jButton30ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton30ActionPerformed
        // TODO add your handling code here:
        int selectedRow = tb_HoaDon.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một hóa đơn để xuất!");
        return;
    }

    // Lấy dữ liệu từ bảng
    String maHoaDon = tb_HoaDon.getValueAt(selectedRow, 0).toString(); // Cột 0: Mã Hóa Đơn
    String soPhong = tb_HoaDon.getValueAt(selectedRow, 2).toString(); // Cột 2: Số phòng
    String maSV = tb_HoaDon.getValueAt(selectedRow, 3).toString();    // Cột 3: Mã SV
    String hoTen = tb_HoaDon.getValueAt(selectedRow, 4).toString();   // Cột 4: Họ tên
    String thang = tb_HoaDon.getValueAt(selectedRow, 5).toString();   // Cột 5: Tháng
    String nam = tb_HoaDon.getValueAt(selectedRow, 6).toString();     // Cột 6: Năm
    String tienPhong = tb_HoaDon.getValueAt(selectedRow, 9).toString().replace(".", ""); // Cột 9: Tiền phòng
    String tienDienNuoc = tb_HoaDon.getValueAt(selectedRow, 10).toString().replace(".", ""); // Cột 10: Tiền điện nước
    String tongCong = tb_HoaDon.getValueAt(selectedRow, 11).toString().replace(".", ""); // Cột 11: Tổng cộng

    // Giả định Thu Ngân (tenNhanVien) và các giá trị khác
    String tenNhanVien = "Admin"; // Có thể lấy từ giao diện hoặc người dùng
    long khuyenMai = 0; // Giả định không có khuyến mãi
    long thanhTien = Long.parseLong(tienPhong) + Long.parseLong(tienDienNuoc); // Tính thành tiền
    long tienKhachDua = Long.parseLong(tongCong); // Giả định khách trả đúng tổng cộng
    long tienThua = 0; // Giả định không thừa tiền

    // Danh sách chi tiết (giả định đơn giản từ Tiền phòng và Tiền điện nước)
    List<ChiTietLichDat> chiTietList = new ArrayList<>();
    chiTietList.add(new ChiTietLichDat("Tiền phòng", 1, Long.parseLong(tienPhong))); // Giả định 1 đơn vị
    chiTietList.add(new ChiTietLichDat("Tiền điện nước", 1, Long.parseLong(tienDienNuoc))); // Giả định 1 đơn vị

    // Mở hộp thoại chọn nơi lưu file
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Chọn nơi lưu hóa đơn PDF");
    fileChooser.setSelectedFile(new File("hoa_don_" + maHoaDon + ".pdf"));

    int userSelection = fileChooser.showSaveDialog(this);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
        File fileToSave = fileChooser.getSelectedFile();

        try {
            com.itextpdf.text.Document document = new com.itextpdf.text.Document(com.itextpdf.text.PageSize.A6, 20, 20, 20, 20); // Lề trái, phải, trên, dưới
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(fileToSave));
            document.open();

            // Font hỗ trợ Unicode
            com.itextpdf.text.pdf.BaseFont bf = com.itextpdf.text.pdf.BaseFont.createFont("c:/windows/fonts/times.ttf", com.itextpdf.text.pdf.BaseFont.IDENTITY_H, com.itextpdf.text.pdf.BaseFont.EMBEDDED);
            com.itextpdf.text.Font fontNormal = new com.itextpdf.text.Font(bf, 10);
            com.itextpdf.text.Font fontBold = new com.itextpdf.text.Font(bf, 12, com.itextpdf.text.Font.BOLD);

            // Header
            com.itextpdf.text.Paragraph header = new com.itextpdf.text.Paragraph("HÓA ĐƠN TIỀN NHÀ", fontBold);
            header.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            header.setSpacingAfter(5);
            document.add(header);

            document.add(new com.itextpdf.text.Paragraph("441 xxxx, Quận xx, TP Hà Nội", fontNormal));
            document.add(new com.itextpdf.text.Paragraph("SDT Cửa Hàng: 09765432", fontNormal));

            document.add(com.itextpdf.text.Chunk.NEWLINE);
            document.add(new com.itextpdf.text.pdf.draw.LineSeparator());

            // Tiêu đề hóa đơn
            com.itextpdf.text.Paragraph title = new com.itextpdf.text.Paragraph("HÓA ĐƠN THANH TOÁN", fontBold);
            title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            title.setSpacingBefore(10);
            title.setSpacingAfter(10);
            document.add(title);

            document.add(new com.itextpdf.text.Paragraph("Số Phiếu: " + maHoaDon, fontNormal));
            document.add(new com.itextpdf.text.Paragraph("Ngày: " + new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new java.util.Date()), fontNormal));
            document.add(new com.itextpdf.text.Paragraph("Thu Ngân: " + tenNhanVien, fontNormal));

            document.add(com.itextpdf.text.Chunk.NEWLINE);
            document.add(new com.itextpdf.text.pdf.draw.LineSeparator());
            document.add(com.itextpdf.text.Chunk.NEWLINE);

            // Bảng sản phẩm
            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3, 1, 2, 3});
            table.setSpacingBefore(5f);
            table.setSpacingAfter(5f);

            table.addCell(getCell("Tên SP", fontBold));
            table.addCell(getCell("SL", fontBold));
            table.addCell(getCell("Giá", fontBold));
            table.addCell(getCell("Thành Tiền", fontBold));

            for (ChiTietLichDat ct : chiTietList) {
                long donGia = (long) ct.getDonGia();
                long thanhTienSP = ct.getSoLuong() * donGia;

                table.addCell(getCell(ct.getTenDV(), fontNormal));
                table.addCell(getCell(String.valueOf(ct.getSoLuong()), fontNormal));
                table.addCell(getCell(String.format("%,d", donGia), fontNormal));
                table.addCell(getCell(String.format("%,d", thanhTienSP), fontNormal));
            }

            document.add(table);

            document.add(new com.itextpdf.text.pdf.draw.LineSeparator());
            // Tổng kết
long tongCongLong = Long.parseLong(tongCong); // chuyển từ String sang long

document.add(getRightAligned("Tổng cộng: " + String.format("%,d", tongCongLong), fontNormal));
document.add(getRightAligned("Khuyến mãi: " + String.format("%,d", khuyenMai), fontNormal));
document.add(getRightAligned("Thành tiền: " + String.format("%,d", thanhTien), fontBold));
document.add(getRightAligned("Tiền khách đưa: " + String.format("%,d", tienKhachDua), fontNormal));
document.add(getRightAligned("Tiền thừa: " + String.format("%,d", tienThua), fontNormal));


            document.add(com.itextpdf.text.Chunk.NEWLINE);
            com.itextpdf.text.Paragraph thank = new com.itextpdf.text.Paragraph("Xin cảm ơn quý khách!\nHẹn gặp lại!", fontNormal);
            thank.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            thank.setSpacingBefore(10);
            document.add(thank);

            document.close();
            JOptionPane.showMessageDialog(this, "Đã xuất PDF thành công:\n" + fileToSave.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xuất PDF:\n" + e.getMessage());
        }
    }
    
    
    }//GEN-LAST:event_jButton30ActionPerformed

    private void cbbHoTen4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbbHoTen4ItemStateChanged
        
    }//GEN-LAST:event_cbbHoTen4ItemStateChanged

    private void cbbHoTen4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbHoTen4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbbHoTen4ActionPerformed

    private void XóaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_XóaActionPerformed
        // TODO add your handling code here:
        int selectrow = tb_SuCo.getSelectedRow();
        if (selectrow != -1) {
            SuCo sc = scList.get(selectrow);
            int option = JOptionPane.showConfirmDialog(this, "BAN CO MUON XOA YEU CAU NAY KHONG ?", "XAC NHAN XOA", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                kn_csdl.deleteSuCo(sc.getMasinhvien());
                showSuCo();
            }
        }
    }//GEN-LAST:event_XóaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GIAODIEN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GIAODIEN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GIAODIEN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GIAODIEN.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GIAODIEN().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Baocaosuco;
    private javax.swing.JPanel TaiKhoan;
    private javax.swing.JButton Xóa;
    private javax.swing.JPanel baocao;
    private javax.swing.JPanel baocao1;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnLoc;
    private javax.swing.JButton btnLoc2;
    private javax.swing.JButton btnLox;
    private javax.swing.JButton btnThemDienNuoc;
    private javax.swing.JButton btnThemPhong;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXemTruoc;
    private javax.swing.JButton btnXemTruoc1;
    private javax.swing.JPanel capnhatthongtinphong;
    private javax.swing.JComboBox<String> cbbGioiTinh;
    private javax.swing.JComboBox<String> cbbHanThanhToan4;
    private javax.swing.JComboBox<String> cbbHoTen4;
    private javax.swing.JComboBox<String> cbbNam2;
    private javax.swing.JComboBox<String> cbbNam4;
    private javax.swing.JComboBox<String> cbbSoPhong;
    private javax.swing.JComboBox<String> cbbSoPhong2;
    private javax.swing.JComboBox<String> cbbSoPhong3;
    private javax.swing.JComboBox<String> cbbSoPhong4;
    private javax.swing.JComboBox<String> cbbTang2;
    private javax.swing.JComboBox<String> cbbTang3;
    private javax.swing.JComboBox<String> cbbTang4;
    private javax.swing.JComboBox<String> cbbThang2;
    private javax.swing.JComboBox<String> cbbThang4;
    private javax.swing.JComboBox<String> cbbToaNha2;
    private javax.swing.JComboBox<String> cbbToaNha3;
    private javax.swing.JComboBox<String> cbbToaNha4;
    private javax.swing.JComboBox<String> cbbTrangThai3;
    private javax.swing.JComboBox<String> cbbTrangThai4;
    private javax.swing.JCheckBox chbBanHoc;
    private javax.swing.JCheckBox chbDieuHoa;
    private javax.swing.JCheckBox chbTuLanh;
    private javax.swing.JCheckBox chbWifi;
    private javax.swing.JPanel chisodien1;
    private javax.swing.JPanel chuyenphong;
    private javax.swing.JPanel hoadon;
    private javax.swing.JPanel home;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton19;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton20;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton25;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton27;
    private javax.swing.JButton jButton28;
    private javax.swing.JButton jButton29;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton30;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel100;
    private javax.swing.JLabel jLabel101;
    private javax.swing.JLabel jLabel102;
    private javax.swing.JLabel jLabel103;
    private javax.swing.JLabel jLabel104;
    private javax.swing.JLabel jLabel105;
    private javax.swing.JLabel jLabel106;
    private javax.swing.JLabel jLabel107;
    private javax.swing.JLabel jLabel108;
    private javax.swing.JLabel jLabel109;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel110;
    private javax.swing.JLabel jLabel111;
    private javax.swing.JLabel jLabel112;
    private javax.swing.JLabel jLabel113;
    private javax.swing.JLabel jLabel115;
    private javax.swing.JLabel jLabel116;
    private javax.swing.JLabel jLabel118;
    private javax.swing.JLabel jLabel119;
    private javax.swing.JLabel jLabel122;
    private javax.swing.JLabel jLabel126;
    private javax.swing.JLabel jLabel127;
    private javax.swing.JLabel jLabel128;
    private javax.swing.JLabel jLabel129;
    private javax.swing.JLabel jLabel130;
    private javax.swing.JLabel jLabel132;
    private javax.swing.JLabel jLabel133;
    private javax.swing.JLabel jLabel134;
    private javax.swing.JLabel jLabel135;
    private javax.swing.JLabel jLabel136;
    private javax.swing.JLabel jLabel137;
    private javax.swing.JLabel jLabel138;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel143;
    private javax.swing.JLabel jLabel144;
    private javax.swing.JLabel jLabel146;
    private javax.swing.JLabel jLabel148;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel150;
    private javax.swing.JLabel jLabel152;
    private javax.swing.JLabel jLabel153;
    private javax.swing.JLabel jLabel155;
    private javax.swing.JLabel jLabel156;
    private javax.swing.JLabel jLabel157;
    private javax.swing.JLabel jLabel158;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel160;
    private javax.swing.JLabel jLabel161;
    private javax.swing.JLabel jLabel162;
    private javax.swing.JLabel jLabel163;
    private javax.swing.JLabel jLabel164;
    private javax.swing.JLabel jLabel166;
    private javax.swing.JLabel jLabel169;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel170;
    private javax.swing.JLabel jLabel171;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel185;
    private javax.swing.JLabel jLabel186;
    private javax.swing.JLabel jLabel187;
    private javax.swing.JLabel jLabel188;
    private javax.swing.JLabel jLabel189;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel191;
    private javax.swing.JLabel jLabel192;
    private javax.swing.JLabel jLabel193;
    private javax.swing.JLabel jLabel198;
    private javax.swing.JLabel jLabel199;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel200;
    private javax.swing.JLabel jLabel202;
    private javax.swing.JLabel jLabel205;
    private javax.swing.JLabel jLabel206;
    private javax.swing.JLabel jLabel208;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel210;
    private javax.swing.JLabel jLabel212;
    private javax.swing.JLabel jLabel213;
    private javax.swing.JLabel jLabel214;
    private javax.swing.JLabel jLabel215;
    private javax.swing.JLabel jLabel216;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JLabel jLabel92;
    private javax.swing.JLabel jLabel94;
    private javax.swing.JLabel jLabel95;
    private javax.swing.JLabel jLabel96;
    private javax.swing.JLabel jLabel97;
    private javax.swing.JLabel jLabel98;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JPanel jPanel49;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JPanel jPanel52;
    private javax.swing.JPanel jPanel53;
    private javax.swing.JPanel jPanel54;
    private javax.swing.JPanel jPanel55;
    private javax.swing.JPanel jPanel56;
    private javax.swing.JPanel jPanel57;
    private javax.swing.JPanel jPanel58;
    private javax.swing.JPanel jPanel59;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel60;
    private javax.swing.JPanel jPanel61;
    private javax.swing.JPanel jPanel62;
    private javax.swing.JPanel jPanel63;
    private javax.swing.JPanel jPanel64;
    private javax.swing.JPanel jPanel65;
    private javax.swing.JPanel jPanel66;
    private javax.swing.JPanel jPanel67;
    private javax.swing.JPanel jPanel68;
    private javax.swing.JPanel jPanel69;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel70;
    private javax.swing.JPanel jPanel71;
    private javax.swing.JPanel jPanel72;
    private javax.swing.JPanel jPanel73;
    private javax.swing.JPanel jPanel74;
    private javax.swing.JPanel jPanel75;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField21;
    private javax.swing.JTextField jTextField22;
    private javax.swing.JTextField jTextField23;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton10;
    private javax.swing.JToggleButton jToggleButton11;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton4;
    private javax.swing.JToggleButton jToggleButton5;
    private javax.swing.JToggleButton jToggleButton6;
    private javax.swing.JToggleButton jToggleButton7;
    private javax.swing.JToggleButton jToggleButton8;
    private javax.swing.JToggleButton jToggleButton9;
    private javax.swing.JLabel lblChoDuyet;
    private javax.swing.JLabel lblChoThanhToan;
    private javax.swing.JLabel lblChoThanhToan1;
    private javax.swing.JLabel lblChoXuLy;
    private javax.swing.JLabel lblDaDuyet;
    private javax.swing.JLabel lblDaThanhToan;
    private javax.swing.JPanel lblDaThue;
    private javax.swing.JLabel lblDaThuee;
    private javax.swing.JLabel lblDangXuLy;
    private javax.swing.JLabel lblHoanThanh;
    private javax.swing.JLabel lblHoanThanh2;
    private javax.swing.JLabel lblKhanCap;
    private javax.swing.JPanel lblPhongTrong;
    private javax.swing.JLabel lblPhongTrongg;
    private javax.swing.JLabel lblTongDoanhThu;
    private javax.swing.JLabel lblTongDoanhThu1;
    private javax.swing.JLabel lblTongHoaDon;
    private javax.swing.JLabel lblTongHoaDon1;
    private javax.swing.JPanel lblTongPhong;
    private javax.swing.JLabel lblTongPhongg;
    private javax.swing.JLabel lblTongYeuCau;
    private javax.swing.JLabel lblTyLeLapDay;
    private javax.swing.JPanel mauhd;
    private javax.swing.JPanel pnMenu;
    private javax.swing.JPanel quanlycongto;
    private javax.swing.JPanel quanlyphong;
    private javax.swing.JPanel quanlysinhvien;
    private javax.swing.JPanel sinhvien;
    private javax.swing.JPanel taohoadon;
    private javax.swing.JTable tb_ChuyenPhong;
    private javax.swing.JTable tb_DienNuoc;
    private javax.swing.JTable tb_HoaDon;
    private javax.swing.JTable tb_Phong;
    private javax.swing.JTable tb_SinhVien;
    private javax.swing.JTable tb_SuCo;
    private javax.swing.JPanel thongke;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtGiaPhong3;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaPhong4;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtMaSV4;
    private javax.swing.JTextField txtNamHoc;
    private javax.swing.JTextField txtNgaySinh;
    private javax.swing.JTextField txtNguoiLH;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtSDTNLH;
    private javax.swing.JTextField txtSoDienCu2;
    private javax.swing.JTextField txtSoDienMoi2;
    private javax.swing.JTextField txtSoNuocCu2;
    private javax.swing.JTextField txtSoNuocMoi2;
    private javax.swing.JTextField txtSucChua3;
    private javax.swing.JLabel txtTamTinh4;
    private javax.swing.JLabel txtThanhTien2;
    private javax.swing.JTextField txtThanhTien4;
    private javax.swing.JTextField txtTienDienNuoc4;
    private javax.swing.JTextField txtTienNha4;
    private javax.swing.JTextField txtTimKiem1;
    private javax.swing.JTextField txtTimKiem5;
    private javax.swing.JTextField txtTimKiem6;
    private javax.swing.JTextField txtTimKiemDN;
    private javax.swing.JTextField txtTimKiemHD;
    private javax.swing.JTextField txtTimKiemPhong;
    private javax.swing.JLabel txtTongCong4;
    private javax.swing.JLabel txtVAT4;
    // End of variables declaration//GEN-END:variables
}
