package project.GUSmodel;

import java.util.Date;

public class purchaseDetails extends TransactionDetails {

    private TransactionDetails detailId;
    private Date expiryDate;

    public purchaseDetails() {
    }

    public purchaseDetails(TransactionDetails detailId, Date expiryDate) {
        this.detailId = detailId;
        this.expiryDate = expiryDate;
    }

    public purchaseDetails(int detailId, int quantity, double unitPrice, Invoices invoiceId, products productId,
            TransactionDetails detailId2, Date expiryDate) {
        super(detailId, quantity, unitPrice, invoiceId, productId);
        detailId = detailId;
        this.expiryDate = expiryDate;
    }

}
