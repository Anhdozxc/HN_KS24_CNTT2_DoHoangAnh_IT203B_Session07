package Bai1;
import Bai1.model.*;
import Bai1.service.*;

public class Main {

    public static void main(String[] args) {

        // tao san pham
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuột", 300000);

        System.out.println("Đã thêm sản phẩm SP01, SP02");

        // tao khach hang
        Customer c1 = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");

        System.out.println("Đã thêm khách hàng");

        // tao don hang
        Order order = new Order("ORD001", c1);

        order.addProduct(p1);
        order.addProduct(p2);
        order.addProduct(p2);

        System.out.println("Đơn hàng ORD001 được tạo");

        // tinh tong tien
        OrderCalculator calculator = new OrderCalculator();

        double total = calculator.calculateTotal(order);

        System.out.println("Tổng tiền: " + (long) total);

        // luu don hang
        OrderRepository repository = new OrderRepository();
        repository.save(order);

        // gui email
        EmailService emailService = new EmailService();
        emailService.sendEmail(order);
    }
}