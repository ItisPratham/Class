package org.example.lambdaFunction2;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SaleRepository {
    private final List<SaleModel> sales = new ArrayList<>();
    public void createSale(SaleModel sale) {
        sales.add(sale);
    }

    public List<SaleModel> getAll() {
        return sales;
    }

    public int noOfSales() {
        return sales.size();
    }

}
