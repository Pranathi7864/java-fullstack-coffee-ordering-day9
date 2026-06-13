package com.example.BruCoffee;

import org.springframework.stereotype.Service;


import java.util.*;
@Service
public class CoffeeService {
    private List<CoffeeModel> orders=new ArrayList<>();
    private int count=1001;
    public CoffeeModel PlaceOrder(CoffeeModel coffee)
    {
        coffee.setId("C"+count);
        count++;

        orders.add(coffee);
        return coffee;

    }
    public List<CoffeeModel> getOrder()
    {
        return orders;
    }



}
