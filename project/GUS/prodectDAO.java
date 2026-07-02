package project.GUS;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import project.GUSmodel.products;

public class prodectDAO extends connectionDAO {

    public void viewproduct(DefaultTableModel model) {

        try {

            model.setRowCount(0);
            re = s.executeQuery("select * FROM Products");
            while (re.next()) {
                int id = re.getInt("PRODUCT_ID");
                String product_name = re.getString("PRODUCT_NAME");
                double cost_price = re.getDouble("COST_PRICE");
                double selling_price = re.getDouble("SELLING_PRICE");
                String categry = re.getString("CATEGORY");
                String barcode = re.getString("BARCODE");
                int quentity = re.getInt("QUANTITY_IN_STOCK");
                int unit_id = re.getInt("UNIT_ID");
                model.addRow(new Object[]{id, product_name, cost_price, selling_price, categry, barcode, quentity, unit_id});
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void addproduct(products opp) {
        try {

            String sql = "INSERT INTO Products " + "(PRODUCT_ID, PRODUCT_NAME, COST_PRICE, SELLING_PRICE,"
                    + " CATEGORY, BARCODE, QUANTITY_IN_STOCK, UNIT_ID) "
                    + "VALUES(" + opp.getProductId() + ",'" + opp.getProductName() + "'," + opp.getCostPrice() + "," + opp.getSellingPrice() + ",'"
                    + opp.getCategory() + "','" + opp.getBarcode() + "'," + opp.getQuantityInStock() + "," + opp.getUnitId().getUnitId() + ")";
            s.executeUpdate(sql);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void updatepeoduct(products opp) {
        try {

            String sql = "UPDATE Products SET " + "PRODUCT_NAME='" + opp.getProductName() + "'," + "COST_PRICE=" + opp.getCostPrice() + ","
                    + "SELLING_PRICE=" + opp.getSellingPrice() + "," + "CATEGORY='" + opp.getCategory() + "',"
                    + "BARCODE='" + opp.getBarcode() + "'," + "QUANTITY_IN_STOCK=" + opp.getQuantityInStock() + ","
                    + "UNIT_ID=" + opp.getUnitId().getUnitId() + " WHERE PRODUCT_ID=" + opp.getProductId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deleteproduct(products opp) {
        try {
            String sql = "DELETE FROM Products " + "WHERE PRODUCT_ID=" + opp.getProductId();
            s.executeUpdate(sql);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public void searchProduct(products opp, DefaultTableModel model) {
        try {
            model.setRowCount((0));
            re = s.executeQuery("SELECT * FROM Products " + "WHERE  PRODUCT_ID=" + opp.getProductId());

            if (re.next()) {
                int id = re.getInt("PRODUCT_ID");
                String product_name = re.getString("PRODUCT_NAME");
                double cost_price = re.getDouble("COST_PRICE");
                double selling_price = re.getDouble("SELLING_PRICE");
                String categry = re.getString("CATEGORY");
                String barcode = re.getString("BARCODE");
                int quentity = re.getInt("QUANTITY_IN_STOCK");
                int unit_id = re.getInt("UNIT_ID");
                model.addRow(new Object[]{id, product_name, cost_price, selling_price, categry, barcode, quentity, unit_id});
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "product is not found ");
            }
        } catch (SQLException ex) {

            ex.printStackTrace();
        }
    }

}
