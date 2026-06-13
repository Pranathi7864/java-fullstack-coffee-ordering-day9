package com.example.coffee;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CoffeeService {
    private List<String> orders=new ArrayList<>();
    public String orderCoffee(String type)
    {
        orders.add(type);
        return "Order Placed for "+type;
    }
    public List<String> getOrders()
    {
        return orders;
    }
}
