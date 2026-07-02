package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.Suppliers;

public class SupplierDAO extends connectionDAO {

    public void viewSupplier(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("SELECT p.Person_ID, p.Name, p.Phone_Number, s.COMPANY_NAME, s.COM_REG_NO"
                    + "FROM Person p JOIN Suppliers s " + "ON p.Person_ID = s.Person_ID");
            while (re.next()) {
                int id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String Company_name = re.getString("COMPANY_NAME");
                String Com_reg_no = re.getString("COM_REG_NO");

                model.addRow(new Object[]{id, name, phone, Company_name, Com_reg_no});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addSupplier(Suppliers su) {
        try {

            String sql_person = "INSERT INTO Person " + "VALUES(" + su.getPersonId() + ",'" + su.getName() + "','" + su.getPhoneNumber() + "')";
            s.executeUpdate(sql_person);

            String sql_supplier = "INSERT INTO Suppliers VALUES(" + su.getPersonId() + ",'" + su.getCompanyName() + "','" + su.getComRegNo() + "')";
            s.executeUpdate(sql_supplier);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateSupplier(Suppliers su) {
        try {
            String sql_person = "UPDATE Person " + "SET Name='" + su.getName() + "', Phone_Number='" + su.getPhoneNumber() + "' WHERE Person_ID=" + su.getPersonId();
            s.executeUpdate(sql_person);

            String sql_supplier = "UPDATE Suppliers " + "SET  COMPANY_NAME='" + su.getCompanyName()
                    + "',  COM_REG_NO='" + su.getComRegNo() + "' WHERE Person_ID=" + su.getPersonId();
            s.executeUpdate(sql_supplier);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteSupplier(Suppliers su) {
        try {
            String sql_Supplier = "DELETE FROM Suppliers " + "WHERE Person_ID=" + su.getPersonId();
            s.executeUpdate(sql_Supplier);

            String sql_person = "DELETE FROM Person " + "WHERE Person_ID=" + su.getPersonId();
            s.executeUpdate(sql_person);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchSupplier(Suppliers su, DefaultTableModel model) {

        try {
            model.setRowCount((0));
            re = s.executeQuery("SELECT p.Person_ID, p.Name, p.Phone_Number, s.COMPANY_NAME, s.COM_REG_NO "+ "FROM Person p JOIN Suppliers s "
                    + "ON p.Person_ID = s.Person_ID "+ "WHERE p.Person_ID = " + su.getPersonId());
            if (re.next()) {

                int person_id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");
                String Company_name = re.getString("COMPANY_NAME");
                String Com_reg_no = re.getString("COM_REG_NO");

                model.addRow(new Object[]{person_id, name, phone, Company_name, Com_reg_no});

            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "Suppliers is not found ");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }
}
