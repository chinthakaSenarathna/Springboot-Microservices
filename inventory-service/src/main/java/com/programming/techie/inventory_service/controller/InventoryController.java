package com.programming.techie.inventory_service.controller;

import com.programming.techie.inventory_service.dto.InventoryResponse;
import com.programming.techie.inventory_service.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // http://localhost:8083/api/inventory/iphone-13,iphone-14

    // http://localhost:8083/api/inventory&skuCode=iphone-13&skuCode=iphone-14
    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResponse> isInInventory(@RequestParam List<String> skuCode){
        return inventoryService.isInInventory(skuCode);
    }

}
