package Business_Logic.Models;

public class LowStockItem {

    private int productId;
    private String productName;
    private int stockQuantity;
    private int threshold;
    private String status;

    public LowStockItem() {}

    public LowStockItem(int productId, String productName, int stockQuantity, int threshold, String status) {
        this.productId = productId;
        this.productName = productName;
        this.stockQuantity = stockQuantity;
        this.threshold = threshold;
        this.status = status;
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

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getThreshold() {
        return threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
