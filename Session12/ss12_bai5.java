import java.sql.*;
import java.util.Scanner;

public class ss12_bai5 {
    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASS = "123456";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            while (true) {
                System.out.println("\n===== RHMS MENU =====");
                System.out.println("1. Danh sách bệnh nhân");
                System.out.println("2. Tiếp nhận bệnh nhân mới");
                System.out.println("3. Cập nhật bệnh án");
                System.out.println("4. Xuất viện & Tính phí");
                System.out.println("5. Thoát");
                System.out.print("Chọn: ");

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        listPatients(conn);
                        break;
                    case 2:
                        addPatient(conn);
                        break;
                    case 3:
                        updatePatient(conn);
                        break;
                    case 4:
                        discharge(conn);
                        break;
                    case 5:
                        conn.close();
                        System.out.println("Thoát");
                        return;
                    default:
                        System.out.println("Chọn sai");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void listPatients(Connection conn) throws Exception {
        String sql = "SELECT * FROM Patients";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        System.out.println("\n--- Danh sách bệnh nhân ---");
        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " | " +
                            rs.getString("name") + " | " +
                            rs.getInt("age") + " | " +
                            rs.getString("department")
            );
        }
    }

    static void addPatient(Connection conn) throws Exception {
        String sql = "INSERT INTO Patients(name, age, department, disease, admission_days) VALUES(?,?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        System.out.print("Tên: ");
        String name = sc.nextLine(); // xử lý được L'Oréal
        System.out.print("Tuổi: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Khoa: ");
        String dept = sc.nextLine();
        System.out.print("Bệnh lý: ");
        String disease = sc.nextLine();
        System.out.print("Số ngày nhập viện: ");
        int days = Integer.parseInt(sc.nextLine());
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, dept);
        ps.setString(4, disease);
        ps.setInt(5, days);
        ps.executeUpdate();
        System.out.println("Thêm thành công");
    }

    static void updatePatient(Connection conn) throws Exception {
        String sql = "UPDATE Patients SET disease=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        System.out.print("Nhập ID bệnh nhân: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Bệnh mới: ");
        String disease = sc.nextLine();
        ps.setString(1, disease);
        ps.setInt(2, id);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Cập nhật thành công");
        } else {
            System.out.println("Không tìm thấy");
        }
    }

    static void discharge(Connection conn) throws Exception {
        System.out.print("Nhập ID bệnh nhân: ");
        int id = Integer.parseInt(sc.nextLine());
        CallableStatement cs = conn.prepareCall("{CALL CALCULATE_DISCHARGE_FEE(?, ?)}");
        cs.setInt(1, id);
        cs.registerOutParameter(2, Types.DOUBLE); // OUT
        cs.execute();
        double fee = cs.getDouble(2);
        System.out.println("💰 Tổng viện phí: " + fee);
        PreparedStatement ps = conn.prepareStatement("DELETE FROM Patients WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Đã xuất viện");
    }
}