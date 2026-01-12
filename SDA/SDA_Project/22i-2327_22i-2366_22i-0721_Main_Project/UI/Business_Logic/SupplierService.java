package Business_Logic;

import Business_Logic.Supplier;
import java.util.List;

public interface SupplierService {

    // Save new supplier into the database
    boolean saveSupplier(Supplier supplier);

}
