package Business_Logic.Models;

public class ReorderRequest {

    private int requestId;
    private int productId;
    private int supplierId;
    private int requestedQuantity;
    private String status;

    public ReorderRequest() {}

    public ReorderRequest(int requestId, int productId, int supplierId, int requestedQuantity, String status) {
        this.requestId = requestId;
        this.productId = productId;
        this.supplierId = supplierId;
        this.requestedQuantity = requestedQuantity;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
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

    public int getRequestedQuantity() {
        return requestedQuantity;
    }

    public void setRequestedQuantity(int requestedQuantity) {
        this.requestedQuantity = requestedQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
