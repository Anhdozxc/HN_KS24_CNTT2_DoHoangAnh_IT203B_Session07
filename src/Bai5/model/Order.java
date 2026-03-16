package Bai5.model;

import java.util.ArrayList;

public class Order {

    private String id;
    private Customer customer;
    private ArrayList<OrderItem> items=new ArrayList<>();

    public Order(String id,Customer customer){
        this.id=id;
        this.customer=customer;
    }

    public void addItem(OrderItem item){
        items.add(item);
    }

    public ArrayList<OrderItem> getItems(){
        return items;
    }

    public String getId(){return id;}
    public Customer getCustomer(){return customer;}
}