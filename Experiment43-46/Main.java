
import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db", "root", "Chitkara@2029");

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Student");

        // ResultSetMetaData
        ResultSetMetaData rm = rs.getMetaData();

        System.out.println("Column Count: " + rm.getColumnCount());

        for (int i = 1; i <= rm.getColumnCount(); i++) {
            System.out.println("Column: " + rm.getColumnName(i));
            System.out.println("Type: " + rm.getColumnTypeName(i));
            System.out.println("Table: " + rm.getTableName(i));
        }

        // DatabaseMetaData
        DatabaseMetaData dm = con.getMetaData();

        System.out.println("\nDatabase: " + dm.getDatabaseProductName());
        System.out.println("Version: " + dm.getDatabaseProductVersion());
        System.out.println("Driver: " + dm.getDriverName());
        System.out.println("Driver Version: " + dm.getDriverVersion());

        con.close();
    }
}
