import java.sql.*;

public class ss12_bai2 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_db";
        String user = "root";
        String password = "";
        double temp = 37.5;
        int heartRate = 80;
        int patientId = 1;

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, temp);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Cập nhật thành công");
            } else {
                System.out.println("Không tìm thấy bệnh nhân");
            }
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}