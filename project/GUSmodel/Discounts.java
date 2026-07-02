package project.GUSmodel;

import java.util.Date;

public class Discounts extends Promotions {

    private String discountType;
    private double discountValue;

    public Discounts() {
    }

    public Discounts(String discountType, double discountValue) {
        this.discountType = discountType;
        this.discountValue = discountValue;
    }

    public Discounts(int promotionId, String promotionName, Date startDate, Date endDate, String discountType,
            double discountValue) {
        super(promotionId, promotionName, startDate, endDate);
        this.discountType = discountType;
        this.discountValue = discountValue;
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(double discountValue) {
        this.discountValue = discountValue;
    }

    public double calculate_Discount(double totalPrice) {

        if (discountType.equalsIgnoreCase("Percentage")) {
            return totalPrice * (discountValue / 100);
        }

        return discountValue;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Discounts{");
        sb.append("discountType=").append(discountType);
        sb.append(", discountValue=").append(discountValue);
        sb.append('}');
        return sb.toString();
    }

}
