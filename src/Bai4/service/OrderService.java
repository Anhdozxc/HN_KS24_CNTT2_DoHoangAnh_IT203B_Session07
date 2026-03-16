package Bai4.service;
import Bai4.model.Order;
import Bai4.repository.OrderRepository;
import Bai4.notification.NotificationService;
public class OrderService {
    private OrderRepository repository;
    private NotificationService notificationService;
    // Dependency Injection qua constructor
    public OrderService(OrderRepository repository, NotificationService notificationService) {
        this.repository = repository;
        this.notificationService = notificationService;
    }
    public void createOrder(Order order) {
        repository.save(order);
        notificationService.send(
                "Đơn hàng " + order.getOrderId() + " đã được tạo",
                "customer"
        );
    }
}