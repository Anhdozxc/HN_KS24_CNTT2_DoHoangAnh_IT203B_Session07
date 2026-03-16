package Bai5.service;
import Bai5.discount.DiscountStrategy;
import Bai5.model.Order;
import Bai5.notification.NotificationService;
import Bai5.payment.PaymentMethod;
import Bai5.repository.OrderRepository;
public class OrderService {
    private OrderRepository repository;
    private NotificationService notification;
    public OrderService(OrderRepository repository, NotificationService notification){
        this.repository=repository;
        this.notification=notification;
    }
    public double processOrder(Order order, DiscountStrategy discount, PaymentMethod payment, double total){
        double finalAmount=discount.apply(total);
        payment.pay(finalAmount);
        repository.save(order);
        notification.send("Đơn hàng "+order.getId());
        return finalAmount;
    }
}