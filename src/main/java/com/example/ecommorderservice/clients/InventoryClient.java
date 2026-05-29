package com.example.ecommorderservice.clients;

import com.example.ecommorderservice.beans.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/*@FeignClient(name = "Inventory-service" ,
        url = "http://localhost:8081/",
        configuration = InventoryClientConfig.class
)*/
@FeignClient(name = "ecomm-inventory-service" ,
        configuration = InventoryClientConfig.class
)
public interface InventoryClient {

    @GetMapping("/inventory/{productId}")
    public Inventory checkInventory(@PathVariable Long productId );
    @PostMapping("/inventory")
    public String addInventory(@RequestBody Inventory inventory);

    @PutMapping("/inventory")
    public String updateInventory(@RequestBody Inventory inventory);


}
