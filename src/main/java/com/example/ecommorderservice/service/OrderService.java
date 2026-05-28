package com.example.ecommorderservice.service;

import com.example.ecommorderservice.Exceptions.CustomException;
import com.example.ecommorderservice.beans.Inventory;
import com.example.ecommorderservice.clients.InventoryClient;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final RestTemplate restTemplate;
    private final RestClient restClient;
    private final InventoryClient inventoryClient;

    public OrderService(RestTemplate restTemplate, RestClient restClient, InventoryClient inventoryClient) {
        this.restTemplate = restTemplate;
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
    }


    public  String PlaceOrder(Long productId)
    {
       //1. String invResponse = restTemplate.getForObject("http://localhost:8081/inventory/"+productId, String.class);
        //String response
        //ResponseEntity<String> entity = restClient.get()
       /*3 ResponseEntity<Inventory> entity = restClient.get()
                .uri("http://localhost:8081/inventory1/{productId}", productId)
                .retrieve()
                //.body(String.class);
                //.toEntity(String.class);
                .onStatus(HttpStatusCode::is4xxClientError,((request, response) ->
                {
                    throw new CustomException(response.getHeaders().toString());
                }))
                .toEntity(Inventory.class);*/

        Inventory inventory = this.inventoryClient.checkInventory(productId);

/*
        System.out.println(entity);
        System.out.println(entity.getBody());
        System.out.println(entity.getHeaders());
        System.out.println(entity.getStatusCode());*/


//        updateInventory(entity.getBody());

        updateInventory(inventory);

       // return  "IN-STOCK".equals(entity.getBody()) ? "Order-placed" :"we cant place your order as we dont have that product.";
        //return  entity.getBody()!=null && entity.getBody().getQuantity()>0 ? "In Stock baba" :"Stock me nahi hai re baba";

        return  inventory!=null && inventory.getQuantity()>0 ? "In Stock baba" :"Stock me nahi hai re baba";

    }

    private void updateInventory(Inventory in) {
        in.setQuantity(in.getQuantity()-1);
        String s = inventoryClient.updateInventory(in);
    /*restClient.post()
            .uri("http://localhost:8081/inventory")
            .body(in)
            .retrieve()
            .toBodilessEntity();*/
        System.out.println("result=>"+s);

    }
}
