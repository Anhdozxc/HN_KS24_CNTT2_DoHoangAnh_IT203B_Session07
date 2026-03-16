package Bai4.repository;
import Bai4.model.Order;
import java.util.ArrayList;
import java.util.List;
public class DatabaseOrderRepository implements OrderRepository {
    private List<Order> orderList = new ArrayList<>();
    public void save(Order order) {

        orderList.add(order);
        System.out.println("Lưu đơn hàng vào database: " + order.getOrderId());
    }
    public List<Order> findAll() {
        return orderList;
    }
}