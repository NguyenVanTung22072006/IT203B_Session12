import java.sql.*;

public class ss12_bai3 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_db";
        String user = "root";
        String password = "";
        int surgeryId = 505;

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            CallableStatement cstmt = conn.prepareCall("{call GET_SURGERY_FEE(?, ?)}");
            cstmt.setInt(1, surgeryId);
            cstmt.registerOutParameter(2, Types.DECIMAL);
            cstmt.execute();
            double cost = cstmt.getDouble(2);
            System.out.println("Chi phí phẫu thuật: " + cost);
            cstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}