package Business_Logic;

import java.util.List;
import java.util.Map;

public interface ProductService {

    // --- CATEGORY BASIC OPERATIONS ---
    List<String> loadAllCategoryNames();

    // name -> id (for dropdowns)
    Map<String, Integer> loadCategoryNameIdMap();

    boolean addCategory(String categoryName);

    boolean deleteCategory(int categoryId);

    // Category list for CategoryPanel (with product_count)
    List<Map<String, Object>> loadCategorySummary();

    // Reset auto-increment like your original CategoryPanel
    void resetCategoryAutoIncrement();

    // --- PRODUCT CREATE ---
    boolean saveProduct(String name, double price, int stock, int categoryId);

    boolean isProductNameDuplicate(String productName);

    int findAvailableProductId();   // gap handling logic

    // --- PRODUCT DELETE ---
    boolean deleteProduct(int productId);

    void shiftProductIdsAfterDelete(int deletedId);

    // For DeleteProductPanel dropdown
    List<Product> getAllProductsSortedByName();

    // --- PRODUCT SEARCH ---
    List<Map<String, Object>> searchProducts(String keyword);

    List<String> getSearchSuggestions(String prefix);

    // --- PRODUCT UPDATE / LOAD ---
    Map<String, Object> loadProductById(int productId);

    boolean updateProduct(int productId, String newName, int newCategoryId, double newPrice);
}
