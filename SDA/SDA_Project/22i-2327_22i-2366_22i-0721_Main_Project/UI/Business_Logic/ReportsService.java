package Business_Logic;

public interface ReportsService {

    // Generate stock summary report (returns text content)
    String generateStockReport();

    // Generate purchase history report between two dates (returns text content)
    String generatePurchaseReport(String startDate, String endDate);

}
