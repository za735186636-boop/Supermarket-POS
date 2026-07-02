package project.GUS;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.TransactionDetails;

public class Transcation_DetailDAO extends connectionDAO {

    public void viewDetails(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("SELECT *  Transaction_Details;");

            while (re.next()) {
                int detailId = re.getInt("DETAIL_ID");
                int quantity = re.getInt("QUANTITY");
                double unitPrice = re.getDouble("UNIT_PRICE");
                int invoiceId = re.getInt("INVOICE_ID");
                int productId = re.getInt("PRODUCT_ID");

                model.addRow(new Object[]{detailId, quantity, unitPrice, invoiceId, productId
                });
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addDetail(TransactionDetails td) {

        try {

            String sql = "INSERT INTO  Transaction_Details; " + "(DETAIL_ID, QUANTITY, UNIT_PRICE, INVOICE_ID, PRODUCT_ID) "
                    + "VALUES(" + td.getDetailId() + "," + td.getQuantity() + "," + td.getUnitPrice() + ","
                    + td.getInvoiceId().getInvoiceId() + "," + td.getProductId().getProductId() + ")";

            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateDetail(TransactionDetails td) {

        try {
            String sql = "UPDATE  Transaction_Details; SET " + "QUANTITY=" + td.getQuantity() + ","
                    + "UNIT_PRICE=" + td.getUnitPrice() + "," + "INVOICE_ID=" + td.getInvoiceId().getInvoiceId() + ","
                    + "PRODUCT_ID=" + td.getProductId().getProductId() + " WHERE DETAIL_ID=" + td.getDetailId();

            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteDetail(TransactionDetails td) {

        try {

            String sql = "DELETE FROM  Transaction_Details; " + "WHERE DETAIL_ID=" + td.getDetailId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchDetail(TransactionDetails td, DefaultTableModel model) {

        try {

            model.setRowCount(0);

            re = s.executeQuery("SELECT * FROM  Transaction_Details; " + "WHERE DETAIL_ID=" + td.getDetailId());

            if (re.next()) {

                /* model.addRow(new Object[]{
                    re.getInt("DETAIL_ID"),
                    re.getInt("QUANTITY"),
                    re.getDouble("UNIT_PRICE"),
                    re.getInt("INVOICE_ID"),
                    re.getInt("PRODUCT_ID")
                });*/
                int detailId = re.getInt("DETAIL_ID");
                int quantity = re.getInt("QUANTITY");
                double unitPrice = re.getDouble("UNIT_PRICE");
                int invoiceId = re.getInt("INVOICE_ID");
                int productId = re.getInt("PRODUCT_ID");

                model.addRow(new Object[]{detailId, quantity, unitPrice, invoiceId, productId});

            } else {

                JOptionPane.showMessageDialog(null, "Detail Not Found");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
