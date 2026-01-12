package Business_Logic.Models;

public class StockInflow {

    private int inflowId;
    private int productId;
    private int supplierId;
    private int quantityReceived;
    private String date;

    public StockInflow() {}

    public StockInflow(int inflowId, int productId, int supplierId, int quantityReceived, String date) {
        this.inflowId = inflowId;
        this.productId = productId;
        this.supplierId = supplierId;
        this.quantityReceived = quantityReceived;
        this.date = date;
    }

    public int getInflowId() {
        return inflowId;
    }

    public void setInflowId(int inflowId) {
        this.inflowId = inflowId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public int getQuantityReceived() {
        return quantityReceived;
    }

    public void setQuantityReceived(int quantityReceived) {
        this.quantityReceived = quantityReceived;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
