package org.example.lambdaFunction2;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {
    private final SaleRepository saleRepository;

    public void createSale(SaleModel sale) {
        saleRepository.createSale(sale);
    }

    public double totalSales() {
        double total = 0.0;
        return saleRepository.getAll().stream().mapToDouble(saleModel -> saleModel.getPricePerUnit()*saleModel.getQuantity()).sum();
        //.map().reduce()
    }

    public double avgSales() {
        int count = saleRepository.noOfSales();
        return count == 0 ? 0 : totalSales() / count;
    }

    public List<String> topProducts() {
        return new ArrayList<>(); //saleRepository.getAll().stream().;
    }
}
