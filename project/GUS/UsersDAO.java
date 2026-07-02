package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.Users;

public class UsersDAO extends connectionDAO {

    public void viewusers(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("SELECT p.Person_ID, p.Name, p.Phone_Number, u.USERNAME  , u.PASSWORD_HASH ,u.JOB_TYPE  " + "FROM Person p JOIN Users u "
                    + "ON p.Person_ID = u.Person_ID");
            while (re.next()) {
                int id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String username = re.getString("USERNAME");
                String password = re.getString("PASSWORD_HASH");
                String job_type = re.getString("JOB_TYPE");

                model.addRow(new Object[]{id, name, phone, username, password, job_type});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addusers(Users us) {
        try {

            String sql_person = "INSERT INTO Person " + "VALUES(" + us.getPersonId() + ",'" + us.getName() + "','" + us.getPhoneNumber() + "')";
            s.executeUpdate(sql_person);

            String sql_customer = "INSERT INTO Users VALUES(" + us.getPersonId() + ",'" + us.getUserName() + "','" + us.getPassword() + "','" + us.getJobType() + "')";

            s.executeUpdate(sql_customer);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatecustomer(Users us) {
        try {
            String sql_person = "UPDATE Person SET Name='" + us.getName() + "', Phone_Number='" + us.getPhoneNumber() + "' WHERE Person_ID=" + us.getPersonId();
            s.executeUpdate(sql_person);

            String sql_Customer = "UPDATE Users SET USERNAME='" + us.getUserName()
                    + "',  PASSWORD_HASH='" + us.getPassword() + "',JOB_TYPE='" + us.getJobType() + "' WHERE Person_ID=" + us.getPersonId();

            s.executeUpdate(sql_Customer);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletecustomer(Users us) {
        try {
            String sql_Customers = "DELETE FROM Users " + "WHERE Person_ID=" + us.getPersonId();
            s.executeUpdate(sql_Customers);

            String sql_person = "DELETE FROM Person " + "WHERE Person_ID=" + us.getPersonId();
            s.executeUpdate(sql_person);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchcustomers(Users us, DefaultTableModel model) {

        try {
            model.setRowCount((0));

            re = s.executeQuery(
                    "SELECT p.Person_ID, p.Name, p.Phone_Number, u.USERNAME, u.PASSWORD_HASH, u.JOB_TYPE "
                    + "FROM Person p "
                    + "JOIN Users u ON p.Person_ID = u.Person_ID "
                    + "WHERE p.Person_ID = " + us.getPersonId()
            );
            if (re.next()) {

                int id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String username = re.getString("USERNAME");
                String password = re.getString("PASSWORD_HASH");
                String job_type = re.getString("JOB_TYPE");

                model.addRow(new Object[]{id, name, phone, username, password, job_type});

            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "Users is not found ");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }

    public String login(String username, String password) {

        try {

            String sql = "SELECT JOB_TYPE " + "FROM Users "
                    + "WHERE USERNAME='" + username + "' " + "AND PASSWORD_HASH='" + password + "'";

            re = s.executeQuery(sql);

            if (re.next()) {

                return re.getString("JOB_TYPE");

            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null;

    }
}
