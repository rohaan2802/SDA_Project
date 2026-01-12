package Business_Logic;

import Business_Logic.Supplier;
import UI.db.DBHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SupplierServiceImpl implements SupplierService {

    @Override
    public boolean saveSupplier(Supplier supplier) {

        String sql = "INSERT INTO suppliers (supplier_name, phone, email, address) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBHandler.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, supplier.getSupplierName());
            pstmt.setString(2, supplier.getPhone());
            pstmt.setString(3, supplier.getEmail());
            pstmt.setString(4, supplier.getAddress());

            pstmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
