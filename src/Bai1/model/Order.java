package Bai1.model;
import java.util.ArrayList;

public class Order {
    private String orderId;
    private Customer customer;
    private ArrayList<Product> productList;
    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        productList = new ArrayList<>();
    }
    // them san pham vao don hang
    public void addProduct(Product p) {
        productList.add(p);
    }
    public ArrayList<Product> getProductList() {
        return productList;
    }
    public String getOrderId() {
        return orderId;
    }
    public Customer getCustomer() {
        return customer;
    }
}