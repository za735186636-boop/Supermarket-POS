package project.GUS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class connectionDAO {

    public static final String DATABASE_URL = "jdbc:oracle:thin:@localhost:1521:XE";
    public static final String DATABASE_USER = "AYMAN";
    public static final String DATABASE_PASSWORD = "1234";
    protected Connection con;
    protected Statement s;
    protected ResultSet re;

    public connectionDAO() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);

            s = con.createStatement();
        } catch (SQLException ex) {
            System.getLogger(personDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (ClassNotFoundException ex) {
            System.getLogger(personDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {

        }
    }

}
