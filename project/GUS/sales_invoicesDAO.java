package project.GUS;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.salesInvoice;

public class sales_invoicesDAO extends connectionDAO {

    public void viewsales_invoices(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            String sql = "SELECT i.INVOICE_ID, i.INVOICE_DATE, " + "i.PERSON_ID, s.PAYMENT_METHOD, " + "s.DISCOUNT_GRANT "
                    + "FROM Invoices i " + "JOIN Sales_Invoices s " + "ON i.INVOICE_ID = s.INVOICE_ID";

            re = s.executeQuery(sql);

            while (re.next()) {
                model.addRow(new Object[]{
                    re.getInt("INVOICE_ID"),
                    re.getTimestamp("INVOICE_DATE"),
                    re.getInt("PERSON_ID"),
                    re.getString("PAYMENT_METHOD"),
                    re.getDouble("DISCOUNT_GRANT")
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addsales_invoices(salesInvoice si) {
        try {

            java.sql.Timestamp ts = new java.sql.Timestamp(si.getInvoicDate().getTime());

            String sql_Invoice = "INSERT INTO Invoices " + "(INVOICE_ID, INVOICE_DATE, PERSON_ID) "
            + "VALUES(" + si.getInvoiceId() + "," + "TIMESTAMP '" + ts.toString() + "'," + si.getPerson().getPersonId() + ")";

            s.executeUpdate(sql_Invoice);

            String sqlSales = "INSERT INTO Sales_Invoices " + "(INVOICE_ID, PAYMENT_METHOD," + " DISCOUNT_GRANT, PERSON_ID) "
                    + "VALUES(" + si.getInvoiceId() + ",'" + si.getPaymentMethod() + "'," + si.getDiscountGrant() + ","
                    + si.getPerson().getPersonId() + ")";

            s.executeUpdate(sqlSales);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatesales_invoices(salesInvoice si) {
        try {
            java.sql.Timestamp ts = new java.sql.Timestamp(si.getInvoicDate().getTime());
            String sqlInvoice = "UPDATE Invoices SET " + "INVOICE_DATE = TIMESTAMP '" + ts.toString() + "', "
                    + "PERSON_ID = " + si.getPerson().getPersonId() + " WHERE INVOICE_ID=" + si.getInvoiceId();

            s.executeUpdate(sqlInvoice);

            String sqlSales = "UPDATE Sales_Invoices SET " + "PAYMENT_METHOD='" + si.getPaymentMethod() + "', "
                    + "DISCOUNT_GRANT=" + si.getDiscountGrant() + ", " + "PERSON_ID="
                    + si.getPerson().getPersonId() + " WHERE INVOICE_ID=" + si.getInvoiceId();

            s.executeUpdate(sqlSales);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletesales_invoices(salesInvoice si) {
        try {
            String sqlSales = "DELETE FROM Sales_Invoices " + "WHERE INVOICE_ID=" + si.getInvoiceId();
            s.executeUpdate(sqlSales);

            String sqlInvoice = "DELETE FROM Invoices " + "WHERE INVOICE_ID=" + si.getInvoiceId();

            s.executeUpdate(sqlInvoice);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void searchsales_invoices(salesInvoice si, DefaultTableModel model) {

        try {
            model.setRowCount((0));

            String sql = "SELECT i.INVOICE_ID," + "i.INVOICE_DATE, " + "i.PERSON_ID, " + "s.PAYMENT_METHOD, "
                    + "s.DISCOUNT_GRANT " + "FROM Invoices i " + "JOIN Sales_Invoices s " + "ON i.INVOICE_ID=s.INVOICE_ID "
                    + "WHERE i.INVOICE_ID=" + si.getInvoiceId();
            re = s.executeQuery(sql);
            if (re.next()) {

                model.addRow(new Object[]{
                    re.getInt("INVOICE_ID"),
                    re.getTimestamp("INVOICE_DATE"),
                    re.getInt("PERSON_ID"),
                    re.getString("PAYMENT_METHOD"),
                    re.getDouble("DISCOUNT_GRANT")
                });

            } else {

                JOptionPane.showMessageDialog(null, "Invoice Not Found");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }
}
