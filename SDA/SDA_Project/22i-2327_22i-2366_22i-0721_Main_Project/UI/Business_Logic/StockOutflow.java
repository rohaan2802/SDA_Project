package Business_Logic.Models;

public class StockOutflow {

    private int outflowId;
    private int productId;
    private int quantity;
    private String reason;
    private String date;

    public StockOutflow() {}

    public StockOutflow(int outflowId, int productId, int quantity, String reason, String date) {
        this.outflowId = outflowId;
        this.productId = productId;
        this.quantity = quantity;
        this.reason = reason;
        this.date = date;
    }

    public int getOutflowId() {
        return outflowId;
    }

    public void setOutflowId(int outflowId) {
        this.outflowId = outflowId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
