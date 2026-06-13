package com.example.BruCoffee;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {
 private CoffeeService service;
 public CoffeeController(CoffeeService service)
 {
     this.service=service;
 }
 @PostMapping
    public CoffeeModel PlaceOrder(@RequestBody CoffeeModel coffee)
 {
     return service.PlaceOrder(coffee);
 }
 @GetMapping
    public List<CoffeeModel> GetOrder()
 {
     return service.getOrder();
 }
}
