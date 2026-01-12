/*
package Business_Logic;

import java.util.List;

public interface StockService {

    // ---------- PRODUCT & SUPPLIER LOADING ----------
    List<String> loadProducts();                // Load product names
    List<Integer> loadProductIds();            // Load product IDs mapped with names

    List<String> loadSuppliers();              // Load supplier names
    List<Integer> loadSupplierIds();           // Load supplier IDs mapped with names


    // ---------- STOCK INFLOW ----------
    boolean recordStockInflow(int productId,
                              int quantityReceived,
                              int supplierId,
                              String date);     // Insert inflow + update stock + supplier_products entry


    // ---------- STOCK OUTFLOW ----------
    boolean recordStockOutflow(int productId,
                               int quantity,
                               String reason);  // Insert outflow + update stock


    // ---------- LOW STOCK LIST ----------
    List<LowStockItem> loadLowStockItems();    // Fetch items where stock <= threshold


    // ---------- REORDER REQUEST ----------
    boolean createReorderRequest(int productId,
                                 int supplierId,
                                 int requestedQty);  // Insert reorder request


    // ---------- SUPPORT CLASS ----------
    public static class LowStockItem {
        public int productId;
        public String productName;
        public int stockQuantity;
        public int threshold;
        public String status;

        public LowStockItem(int productId, String productName,
                            int stockQuantity, int threshold, String status) {
            this.productId = productId;
            this.productName = productName;
            this.stockQuantity = stockQuantity;
            this.threshold = threshold;
            this.status = status;
        }
    }
}
*/


package Business_Logic;

import java.util.List;

public interface StockService {

    // ---------- PRODUCT & SUPPLIER LOADING ----------
    List<String> loadProducts();
    List<Integer> loadProductIds();
    List<String> loadSuppliers();
    List<Integer> loadSupplierIds();

    // ---------- STOCK INFLOW ----------
    boolean recordStockInflow(int productId,
                              int quantityReceived,
                              int supplierId,
                              String date);

    // ---------- STOCK OUTFLOW ----------
    boolean recordStockOutflow(int productId,
                               int quantity,
                               String reason);

    // ---------- LOW STOCK LIST ----------
    List<LowStockItem> loadLowStockItems();

    // ---------- REORDER REQUEST ----------
    boolean createReorderRequest(int productId,
                                 int supplierId,
                                 int requestedQty);

    // ---------- OBSERVER PATTERN ----------
    void addStockObserver(Runnable observer);
    void notifyStockObservers();

    // ---------- SUPPORT CLASS ----------
    public static class LowStockItem {
        public int productId;
        public String productName;
        public int stockQuantity;
        public int threshold;
        public String status;

        public LowStockItem(int productId, String productName,
                            int stockQuantity, int threshold, String status) {
            this.productId = productId;
            this.productName = productName;
            this.stockQuantity = stockQuantity;
            this.threshold = threshold;
            this.status = status;
        }
    }
}
