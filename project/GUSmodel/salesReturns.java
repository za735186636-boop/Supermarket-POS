package project.GUSmodel;

import java.util.Date;

public class salesReturns {

    private int returnId;
    private int returnedQuantity;
    private Date returnDate;
    private String returnReason;
    private String returnStatus;
    private String actionTaken;
    private Date approvalDate;
    private String rejectionReason;
    private salesInvoice invoiceId;
    private products productId;
    private Manager approvalBy;
    private Cashier cashierId;

    public salesReturns() {
    }

    public salesReturns(int returnId, int returnedQuantity, Date returnDate, String returnReason, String returnStatus,
            String actionTaken, Date approvalDate, String rejectionReason, salesInvoice invoiceId, products productId,
            Manager approvalBy, Cashier cashierId) {
        this.returnId = returnId;
        this.returnedQuantity = returnedQuantity;
        this.returnDate = returnDate;
        this.returnReason = returnReason;
        this.returnStatus = returnStatus;
        this.actionTaken = actionTaken;
        this.approvalDate = approvalDate;
        this.rejectionReason = rejectionReason;
        this.invoiceId = invoiceId;
        this.productId = productId;
        this.approvalBy = approvalBy;
        this.cashierId = cashierId;
    }

    public int getReturnId() {
        return returnId;
    }

    public void setReturnId(int returnId) {
        this.returnId = returnId;
    }

    public int getReturnedQuantity() {
        return returnedQuantity;
    }

    public void setReturnedQuantity(int returnedQuantity) {
        this.returnedQuantity = returnedQuantity;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public String getReturnReason() {
        return returnReason;
    }

    public void setReturnReason(String returnReason) {
        this.returnReason = returnReason;
    }

    public String getReturnStatus() {
        return returnStatus;
    }

    public void setReturnStatus(String returnStatus) {
        this.returnStatus = returnStatus;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public void setActionTaken(String actionTaken) {
        this.actionTaken = actionTaken;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public salesInvoice getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(salesInvoice invoiceId) {
        this.invoiceId = invoiceId;
    }

    public products getProductId() {
        return productId;
    }

    public void setProductId(products productId) {
        this.productId = productId;
    }

    public Manager getApprovalBy() {
        return approvalBy;
    }

    public void setApprovalBy(Manager approvalBy) {
        this.approvalBy = approvalBy;
    }

    public Cashier getCashierId() {
        return cashierId;
    }

    public void setCashierId(Cashier cashierId) {
        this.cashierId = cashierId;
    }

    // حساب المبلغ المرتجع
    public double calculateRefundAmount() {
        return returnedQuantity * productId.getSellingPrice();
    }
// التحقق من صحة الكمية المرتجعة

    public boolean isValidReturn() {
        return returnedQuantity > 0;
    }
    // الموافقة على طلب الإرجا

    public void approveReturn(Manager manager) {
        this.returnStatus = "Approved";
        this.approvalBy = manager;
        this.approvalDate = new Date();
    }
    // رفض طلب الإرجاع

    public void rejectReturn(Manager manager, String reason) {
        this.returnStatus = "Rejected";
        this.approvalBy = manager;
        this.approvalDate = new Date();
        this.rejectionReason = reason;
    }

    public void returnToStock() {
        if ("Approved".equals(returnStatus)) {
            productId.setQuantityInStock(
                    productId.getQuantityInStock() + returnedQuantity
            );
        }
    }
}
