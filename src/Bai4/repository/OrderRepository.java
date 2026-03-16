package Bai4.repository;
import Bai4.model.Order;
import java.util.List;
public interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}