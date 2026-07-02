package project.GUSmodel;

import java.util.ArrayList;
import java.util.Date;

public class salesInvoice extends Invoices {

    private String paymentMethod;
    private double discountGrant;

    private ArrayList<TransactionDetails> details = new ArrayList<>();

    public salesInvoice() {
    }

    public salesInvoice(int invoiceId, Date invoicDate, Person person, String paymentMethod, double discountGrant) {
        super(invoiceId, invoicDate, person);
        this.paymentMethod = paymentMethod;
        this.discountGrant = discountGrant;
    }

    public salesInvoice(String paymentMethod, double discountGrant) {
        this.paymentMethod = paymentMethod;
        this.discountGrant = discountGrant;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getDiscountGrant() {
        return discountGrant;
    }

    public void setDiscountGrant(double discountGrant) {
        this.discountGrant = discountGrant;
    }

    public void addDetail(TransactionDetails detail) {
        details.add(detail);
    }

    public double getSubTotal() {
        double total = 0;

        for (TransactionDetails detail : details) {
            total += detail.total();
        }

        return total;
    }

    public double getNetTotals() {
        return getSubTotal() - (getSubTotal() * discountGrant / 100);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("salesInvoice{");
        sb.append("paymentMethod=").append(paymentMethod);
        sb.append(", discountGrant=").append(discountGrant);
        sb.append(", details=").append(details);
        sb.append('}');
        return sb.toString();
    }

}
