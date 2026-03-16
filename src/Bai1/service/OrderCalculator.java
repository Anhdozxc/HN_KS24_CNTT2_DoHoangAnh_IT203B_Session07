package Bai1.service;
import Bai1.model.Order;
import Bai1.model.Product;

public class OrderCalculator {

    // tinh tong tien don hang
    public double calculateTotal(Order order) {

        double total = 0;

        for (Product p : order.getProductList()) {
            total = total + p.getPrice();
        }

        return total;
    }
}