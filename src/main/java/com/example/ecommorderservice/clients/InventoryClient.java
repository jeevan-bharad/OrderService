package com.example.ecommorderservice.clients;

import com.example.ecommorderservice.beans.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "Inventory-service" ,
        url = "http://localhost:8081/inventory",
        configuration = InventoryClientConfig.class
)
public interface InventoryClient {

    @GetMapping("/{productId}")
    public Inventory checkInventory(@PathVariable Long productId );
    @PostMapping
    public String addInventory(@RequestBody Inventory inventory);

    @PutMapping
    public String updateInventory(@RequestBody Inventory inventory);


}
