package com.loki.inventory_svc.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @GetMapping("/check")
    public String getInventory() throws Exception {
        // Thread.sleep(1000);
        // throw new Exception("Inventory service is down");
        return "Inventory";
    }

    @GetMapping("/all")
    public List<String> getAllInventory(@RequestParam(value = "prodId", defaultValue = "1") Long prodId)
            throws Exception {
        // Thread.sleep(15000);
        return Arrays.asList("Inventory 1", "Inventory 2", "Inventory 3");
        // throw new Exception("Inventory service is down");
    }

}
