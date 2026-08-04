package com.example.demo.inventory.Sales;

import com.example.demo.inventory.SaleItem.SaleItemDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<SaleResponseDto> createSale(@RequestBody SaleRequestDto requestDto) {
        return new ResponseEntity<>(saleService.createSale(requestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<SaleResponseDto>> getAllSales() {
        return ResponseEntity.ok(saleService.getAllSales());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaleResponseDto> getSaleById(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.getSaleById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        saleService.deleteSale(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{saleId}/products")
    public ResponseEntity<SaleResponseDto> addProductsToSale(
            @PathVariable Long saleId,
            @RequestBody List<SaleItemDto> itemsToAdd) {
        return ResponseEntity.ok(saleService.addProductsToSale(saleId, itemsToAdd));
    }

    @DeleteMapping("/{saleId}/products")
    public ResponseEntity<SaleResponseDto> deleteProductsFromSale(
            @PathVariable Long saleId,
            @RequestBody List<Long> itemIdsToDelete) {
        return ResponseEntity.ok(saleService.deleteProductsFromSale(saleId, itemIdsToDelete));
    }
}
