package project.GUSmodel;

import java.util.Date;

public class Payments {

    private int paymentId;
    private double paidAmount;
    private String paymentMethod;
    private Date paymentDate;
    private Invoices invoiceId;

    public Payments() {
    }

    public Payments(int paymentId, double paidAmount, String paymentMethod, Date paymentDate, Invoices invoiceId) {
        this.paymentId = paymentId;
        this.paidAmount = paidAmount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.invoiceId = invoiceId;
    }
}
