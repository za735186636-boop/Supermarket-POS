package project.GUS;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.Invoices;

public class invoicesDAO extends connectionDAO {

    public void viewinvoices(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("select * FROM invoices");
            while (re.next()) {
                int invoiceId = re.getInt("INVOICE_ID");
                java.sql.Timestamp invoiceDate = re.getTimestamp("INVOICE_DATE");
                int personId = re.getInt("PERSON_ID");

                model.addRow(new Object[]{invoiceId, invoiceDate, personId});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addinvoices(Invoices in) {
        try {

            String sql = "INSERT INTO Invoices " + "(INVOICE_ID, INVOICE_DATE, PERSON_ID) "
            + "VALUES(" + in.getInvoiceId() + "," + "TO_TIMESTAMP('" + new java.sql.Timestamp(in.getInvoicDate().getTime())
                    + "','YYYY-MM-DD HH24:MI:SS.FF')," + in.getPerson().getPersonId() + ")";

            s.executeUpdate(sql);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updateinvoices(Invoices in) {
        try {
            String sql = "UPDATE Invoices SET " + "INVOICE_DATE = TO_TIMESTAMP('"
                    + new java.sql.Timestamp(in.getInvoicDate().getTime()) + "','YYYY-MM-DD HH24:MI:SS.FF'),"
                    + "PERSON_ID = " + in.getPerson().getPersonId() + " WHERE INVOICE_ID=" + in.getInvoiceId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteinvoices(Invoices in) {
        try {

            String sql = "DELETE FROM Invoices " + "WHERE INVOICE_ID=" + in.getInvoiceId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public void searchinvoices(Invoices in, DefaultTableModel model) {

        try {
            model.setRowCount((0));
            re = s.executeQuery("SELECT * FROM Invoices " + "WHERE INVOICE_ID=" + in.getInvoiceId());

            if (re.next()) {

                /* model.addRow(new Object[]{
                    re.getInt("INVOICE_ID"),
                    re.getTimestamp("INVOICE_DATE"),
                    re.getInt("PERSON_ID")
                    });*/
                int invoiceId = re.getInt("INVOICE_ID");
                java.sql.Timestamp invoiceDate = re.getTimestamp("INVOICE_DATE");
                int personId = re.getInt("PERSON_ID");

                model.addRow(new Object[]{invoiceId, invoiceDate, personId});

            } else {

                JOptionPane.showMessageDialog(null, "Invoice Not Found");
            }

        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }

}
