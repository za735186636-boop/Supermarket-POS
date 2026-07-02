package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.Person;

public class personDAO extends connectionDAO {

    public personDAO() {
        super();
    }
        /* public void viewperson() {
        try {
            re = s.executeQuery("select * from Person");
            while (re.next()) {

                System.out.println("person_id" + re.getInt("Person_ID"));
                System.out.println("person_name" + re.getString("Name"));
            }
        } catch (SQLException ex) {
            System.getLogger(personDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
         */
    public void viewPerson(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("select * FROM Person");
            while (re.next()) {
                int id = re.getInt("Person_ID");
                String name = re.getString("Name");
                String phone = re.getString("Phone_Number");

                model.addRow(new Object[]{id, name, phone});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addPerson(Person opp) {
        try {

            String sql = "INSERT INTO Person " + "VALUES(" + opp.getPersonId() + ",'" + opp.getName() + "','" + opp.getPhoneNumber() + "')";
            s.executeUpdate(sql);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatePerson(Person opp) {
        try {
            String sql = "UPDATE Person " + "SET Name='" + opp.getName() + "', Phone_Number='" + opp.getPhoneNumber() + "' WHERE Person_ID=" + opp.getPersonId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletePerson(Person opp) {
        try {
            String sql = "DELETE FROM Person " + "WHERE Person_ID=" + opp.getPersonId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        
    }

    public void searchPerson(Person opp, DefaultTableModel model) {

        try {
            model.setRowCount((0));
            re = s.executeQuery("SELECT * FROM Person " + "WHERE Person_ID=" + opp.getPersonId());

            if (re.next()) {

                int person_id = re.getInt("Person_ID");

                String name = re.getString("Name");

                String phone = re.getString("Phone_Number");
                model.addRow(new Object[]{person_id, name, phone});

            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "person is not found ");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }

}
