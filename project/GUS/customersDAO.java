package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.Customers;

public class customersDAO extends connectionDAO {

    public void viewcustomers(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("SELECT p.Person_ID, p.Name, p.Phone_Number, c.Address, c.credit_date " + "FROM Person p JOIN Customers c "
                    + "ON p.Person_ID = c.Person_ID");
            while (re.next()) {
                int id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String Adders = re.getString("Address");
                java.sql.Date date = re.getDate("credit_date");

                model.addRow(new Object[]{id, name, phone, Adders, date});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addcustomer(Customers cu) {
        try {

            String sql_person = "INSERT INTO Person " + "VALUES(" + cu.getPersonId() + ",'" + cu.getName() + "','" + cu.getPhoneNumber() + "')";
            s.executeUpdate(sql_person);

            java.sql.Date sqlDate = new java.sql.Date(cu.getCreditDate().getTime());

            String sql_customer = "INSERT INTO Customers VALUES(" + cu.getPersonId() + ",'" + cu.getAddress() + "',DATE '" + sqlDate.toString() + "')";

            s.executeUpdate(sql_customer);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatecustomer(Customers cu) {
        try {
            String sql_person = "UPDATE Person SET Name='" + cu.getName() + "', Phone_Number='" + cu.getPhoneNumber() + "' WHERE Person_ID=" + cu.getPersonId();
            s.executeUpdate(sql_person);

            java.sql.Date sqlDate
                    = new java.sql.Date(cu.getCreditDate().getTime());

            String sql_Customer = "UPDATE Customers SET Address='" + cu.getAddress()
                    + "', Credit_Date = DATE '" + sqlDate.toString() + "' WHERE Person_ID=" + cu.getPersonId();

            s.executeUpdate(sql_Customer);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletecustomer(Customers cu) {
        try {
            String sql_Customers = "DELETE FROM Customers " + "WHERE Person_ID=" + cu.getPersonId();
            s.executeUpdate(sql_Customers);

            String sql_person = "DELETE FROM Person " + "WHERE Person_ID=" + cu.getPersonId();
            s.executeUpdate(sql_person);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchcustomers(Customers cu, DefaultTableModel model) {

        try {
            model.setRowCount((0));
            re = s.executeQuery("SELECT p.Person_ID, p.Name, p.Phone_Number, c.Address, c.credit_date " + "FROM Person p JOIN Customers c "
                    + "ON p.Person_ID = c.Person_ID " + "WHERE p.Person_ID = " + cu.getPersonId());
            if (re.next()) {

                int person_id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String Adders = re.getString("Address");
                java.sql.Date date = re.getDate("credit_date");

                model.addRow(new Object[]{person_id, name, phone, Adders, date});

            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "Customer is not found ");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }
}
