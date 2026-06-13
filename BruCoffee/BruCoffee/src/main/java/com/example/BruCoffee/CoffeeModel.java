package com.example.BruCoffee;

public class CoffeeModel {
    private String customer;
    private String coffee;
    private String id;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void setCustomer(String customer)
    {
        this.customer=customer;
    }
    public String getCustomer()
    {
        return customer;
    }
    public void setCoffee(String coffee)
    {
        this.coffee=coffee;
    }
    public String getCoffee()
    {
        return coffee;
    }
}
