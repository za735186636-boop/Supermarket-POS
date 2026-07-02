package project.GUSmodel;

import java.util.Date;

public class Offers extends Promotions {

    private int freeQuantity;
    private int minReqQuantity;

    public Offers() {
    }

    public Offers(int freeQuantity, int minReqQuantity) {
        this.freeQuantity = freeQuantity;
        this.minReqQuantity = minReqQuantity;
    }

    public Offers(int promotionId, String promotionName, Date startDate, Date endDate, int freeQuantity,
            int minReqQuantity) {
        super(promotionId, promotionName, startDate, endDate);
        this.freeQuantity = freeQuantity;
        this.minReqQuantity = minReqQuantity;
    }

    public int getFreeQuantity() {
        return freeQuantity;
    }

    public void setFreeQuantity(int freeQuantity) {
        this.freeQuantity = freeQuantity;
    }

    public int getMinReqQuantity() {
        return minReqQuantity;
    }

    public void setMinReqQuantity(int minReqQuantity) {
        this.minReqQuantity = minReqQuantity;
    }
//دالة للتحقق من عرض للعميل 

    public boolean isEligible(int quantity) {
        return quantity >= minReqQuantity;
    }
//دالة لحساب الكمية المجانية

    public int FreeQuentity(int quantity) {
        if (quantity < minReqQuantity) {
            return 0;
        }

        return (quantity / minReqQuantity) * freeQuantity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Offers{");
        sb.append("freeQuantity=").append(freeQuantity);
        sb.append(", minReqQuantity=").append(minReqQuantity);
        sb.append('}');
        return sb.toString();
    }

}
