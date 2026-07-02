
package project.GUSmodel;

import java.util.Date;


public class purchaseInvoice extends Invoices {

    private double shippingCost;

    public purchaseInvoice() {
    }

    public purchaseInvoice(double shippingCost) {
        this.shippingCost = shippingCost;
    }

    public purchaseInvoice(int invoiceId, Date invoicDate, Person person, double shippingCost) {
        super(invoiceId, invoicDate, person);
        this.shippingCost = shippingCost;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("purchaseInvoice{");
        sb.append("shippingCost=").append(shippingCost);
        sb.append('}');
        return sb.toString();
    }

}

