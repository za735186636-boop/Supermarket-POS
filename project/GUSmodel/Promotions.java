
package project.GUSmodel;


import java.util.Date;

public class Promotions {

    protected int promotionId;
    protected String promotionName;
    protected Date startDate;
    protected Date endDate;

    public Promotions() {
    }

    public Promotions(int promotionId, String promotionName, Date startDate, Date endDate) {
        this.promotionId = promotionId;
        this.promotionName = promotionName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getPromotionId() {
        return promotionId;
    }

    public String getPromotionName() {
        return promotionName;
    }

    public void setPromotionName(String promotionName) {
        this.promotionName = promotionName;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    //دالة للتحقق من صلاحية العروض والخصومات
    public boolean isActive() {
        Date currentDate = new Date();

        return currentDate.after(getStartDate()) && currentDate.before(getEndDate());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Promotions{");
        sb.append("promotionId=").append(promotionId);
        sb.append(", promotionName=").append(promotionName);
        sb.append(", startDate=").append(startDate);
        sb.append(", endDate=").append(endDate);
        sb.append('}');
        return sb.toString();
    }

}
