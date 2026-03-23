import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class ss12_bai4 {
    static class TestResult {
        private String data;
        public TestResult(String data) {
            this.data = data;
        }
        public String getData() {
            return data;
        }
    }

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root";
        String password = "123456";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            List<TestResult> list = new ArrayList<>();
            for (int i = 1; i <= 1000; i++) {
                list.add(new TestResult("Result " + i));
            }
            String sql = "INSERT INTO Results(data) VALUES(?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            for (TestResult tr : list) {
                pstmt.setString(1, tr.getData());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            System.out.println("Insert thành công 1000 bản ghi");
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}