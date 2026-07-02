package project.GUSmodel;

public class ProductPromotion {

    private products porductId;
    private Promotions promotionId;
    private double discountRate;

    public ProductPromotion() {
    }

    public ProductPromotion(products porductId, Promotions promotionId, double discountRate) {
        this.porductId = porductId;
        this.promotionId = promotionId;
        this.discountRate = discountRate;
    }

}
