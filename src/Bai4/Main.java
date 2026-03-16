package Bai4;
import Bai4.model.Order;
import Bai4.repository.*;
import Bai4.notification.*;
import Bai4.service.OrderService;
public class Main { public static void main(String[] args) {
        // dùng FileRepository + Email
        OrderRepository repo1 = new FileOrderRepository();
        NotificationService noti1 = new EmailService();
        OrderService service1 = new OrderService(repo1, noti1);
        Order order1 = new Order("ORD001");
        service1.createOrder(order1);

        System.out.println();
        // đổi sang Database + SMS
        OrderRepository repo2 = new DatabaseOrderRepository();
        NotificationService noti2 = new SMSNotification();
        OrderService service2 = new OrderService(repo2, noti2);
        Order order2 = new Order("ORD002");
        service2.createOrder(order2);
    }
}