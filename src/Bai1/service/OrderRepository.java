package Bai1.service;
import Bai1.model.Order;
public class OrderRepository {
    // luu don hang
    public void save(Order order) {

        System.out.println("Đã lưu đơn hàng " + order.getOrderId());
    }
}