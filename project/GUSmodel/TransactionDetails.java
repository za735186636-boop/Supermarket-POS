package project.GUSmodel;

public class TransactionDetails {

    protected int detailId;
    protected int quantity;
    protected double unitPrice;
    protected Invoices invoiceId;
    protected products productId;

    public TransactionDetails() {
    }

    public TransactionDetails(int detailId, int quantity, double unitPrice, Invoices invoiceId, products productId) {
        this.detailId = detailId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.invoiceId = invoiceId;
        this.productId = productId;
    }

    public int getDetailId() {
        return detailId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Invoices getInvoiceId() {
        return invoiceId;
    }

    public products getProductId() {
        return productId;
    }

    public double total() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TransactionDetails{");
        sb.append("detailId=").append(detailId);
        sb.append(", quantity=").append(quantity);
        sb.append(", unitPrice=").append(unitPrice);
        sb.append(", invoiceId=").append(invoiceId);
        sb.append(", productId=").append(productId);
        sb.append("total").append(total());
        sb.append('}');
        return sb.toString();
    }

}
