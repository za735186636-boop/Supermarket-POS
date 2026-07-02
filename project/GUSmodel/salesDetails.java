package project.GUSmodel;

public class salesDetails extends TransactionDetails {

    private TransactionDetails detailId;

    public salesDetails() {
    }

    /* public salesDetails(TransactionDetails detailId) {
        this.detailId = detailId;
    }

    public salesDetails(int detailId, int quantity, double unitPrice, Invoices invoiceId, products productId,
            TransactionDetails detailId2) {
        super(detailId, quantity, unitPrice, invoiceId, productId);
       this.detailId = detailId2;
    }*/
    public salesDetails(int detailId,int quantity,double unitPrice,Invoices invoiceId,products productId) {

        super(detailId,quantity,unitPrice,invoiceId,productId);
    }

}
