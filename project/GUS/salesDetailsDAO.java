package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.salesDetails;

public class salesDetailsDAO extends connectionDAO {

    public void viewsalesDetails(DefaultTableModel model) {

        try {
            model.setRowCount(0);

            re = s.executeQuery("SELECT * FROM SALES_DETAILS");
            while (re.next()) {

                model.addRow(new Object[]{
                    re.getInt("DETAIL_ID"),
                    re.getInt("INVOICE_ID"),
                    re.getInt("PRODUCT_ID")});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addsalesDetails(salesDetails sd) {

        try {

            String sql = "INSERT INTO SALES_DETAILS " + "(DETAIL_ID, INVOICE_ID, PRODUCT_ID) "
                    + "VALUES(" + sd.getDetailId() + "," + sd.getInvoiceId().getInvoiceId() + "," + sd.getProductId().getProductId() + ")";

            s.executeUpdate(sql);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatesalesDetails(salesDetails sd) {

        try {

            String sql = "UPDATE SALES_DETAILS SET " + "INVOICE_ID=" + sd.getInvoiceId().getInvoiceId()
                    + ", PRODUCT_ID=" + sd.getProductId().getProductId() + " WHERE DETAIL_ID=" + sd.getDetailId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletesalesDetails(salesDetails sd) {

        try {

            String sql = "DELETE FROM SALES_DETAILS " + "WHERE DETAIL_ID=" + sd.getDetailId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchsalesDetails(
            salesDetails sd,
            DefaultTableModel model) {

        try {

            model.setRowCount(0);

            re = s.executeQuery("SELECT * FROM SALES_DETAILS "+ "WHERE DETAIL_ID="+ sd.getDetailId());

            if (re.next()) {

                model.addRow(new Object[]{
                    re.getInt("DETAIL_ID"),
                    re.getInt("INVOICE_ID"),
                    re.getInt("PRODUCT_ID")
                });
            } else {
                javax.swing.JOptionPane.showMessageDialog( null, "Record Not Found");
           }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

}
