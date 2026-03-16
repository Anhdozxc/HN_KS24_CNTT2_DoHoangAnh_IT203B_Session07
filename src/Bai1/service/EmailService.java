package Bai1.service;
import Bai1.model.Order;
public class EmailService {

    // gui email xac nhan
    public void sendEmail(Order order) {
        String email = order.getCustomer().getEmail();

        System.out.println("Đã gửi email đến " + email + ": Đơn hàng "
                + order.getOrderId() + " đã được tạo");
    }
}