package project.GUSmodel;

public class products {

    private int productId;
    private String productName;
    private double costPrice;
    private double sellingPrice;
    private String category;
    private String barcode;
    private int quantityInStock;
    private Units unitId;
    private Promotions promotion;

    public products() {
    }

    public products(int productId, String productName, double costPrice, double sellingPrice, String category,
            String barcode, int quantityInStock, Units unitId) {
        this.productId = productId;
        this.productName = productName;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.category = category;
        this.barcode = barcode;
        this.quantityInStock = quantityInStock;
        this.unitId = unitId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }
    

    public String getProductName() {
        return productName;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public String getCategory() {
        return category;
    }

    public String getBarcode() {
        return barcode;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public Units getUnitId() {
        return unitId;
    }

    //دالة لالادخال
    public void add_Product(int quentity) {
        this.quantityInStock += quentity;
    }

    boolean isEmpty() {
        return quantityInStock == 0;
    }
//دالة  للبحث

    public boolean search_product(String item) {
        if (isEmpty()) {
            System.out.println("product it is empty");
        } else if (item.equalsIgnoreCase(productName)) {
            System.out.println("item is found :" + item);
            return true;

        } else {
            System.out.println("product is not found ");
        }
        return false;
    }

    //دالة لحساب الربح
    public double ProfitCalculation() {
        return (sellingPrice - costPrice) * quantityInStock;
    }
//دالة للتحقق من التكلفة والمخزون وتحديث المخزون

    public boolean cost_calculation(int requiredQty) {
        if (sellingPrice < costPrice) {
            System.out.println("you cannot sell for less than cost");
            return false;
        }
        if (quantityInStock <= 0 || quantityInStock <= requiredQty) {
            System.out.println("Quantity not available");
            return false;
        }
        quantityInStock -= requiredQty;
        System.out.println("Sale successfully");
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("products{");
        sb.append("productId=").append(productId);
        sb.append(", productName=").append(productName);
        sb.append(", costPrice=").append(costPrice);
        sb.append(", sellingPrice=").append(sellingPrice);
        sb.append(", category=").append(category);
        sb.append(", barcode=").append(barcode);
        sb.append(", quantityInStock=").append(quantityInStock);
        sb.append(", unitId=").append(unitId != null ? unitId.getUnitName() : "None");
        sb.append('}');
        return sb.toString();
    }

}
