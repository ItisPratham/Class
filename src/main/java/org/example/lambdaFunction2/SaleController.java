package org.example.lambdaFunction2;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/sale")
public class SaleController {
    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<String> saleEntry(@RequestBody SaleModel sale){
        saleService.createSale(sale);
        return ResponseEntity.ok("Sale created");
    }


    @GetMapping("/total")
    public ResponseEntity<String> totalSale(){
        return ResponseEntity.ok("Total Sale is : $" + saleService.totalSales());
    }
    @GetMapping("/avg")
    public ResponseEntity<String> avgSale(){
        return ResponseEntity.ok("Average Sale is : $" + saleService.avgSales());
    }
    @GetMapping("/top")
    public ResponseEntity<List<String>> saleEntry(){
        return ResponseEntity.ok(saleService.topProducts());
    }
}
