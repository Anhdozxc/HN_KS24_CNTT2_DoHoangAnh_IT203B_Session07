package Bai5;
import Bai5.discount.*;
import Bai5.model.*;
import Bai5.notification.*;
import Bai5.payment.*;
import Bai5.repository.*;
import Bai5.service.*;
public class Main {
    public static void main(String[] args) {
        Product p=new Product("SP01","Laptop",15000000,"Điện tử");
        Customer c=new Customer("Do Hoang Anh","anh@gmail.com","0123456789");
        Order order=new Order("ORD001",c);
        order.addItem(new OrderItem(p,1));

        InvoiceGenerator invoice=new InvoiceGenerator();
        double total=invoice.printInvoice(order);

        DiscountStrategy discount=new PercentageDiscount(10);

        PaymentMethod payment=new CreditCardPayment();

        OrderRepository repo=new FileOrderRepository();
        NotificationService noti=new EmailNotification();
        OrderService service=new OrderService(repo,noti);
        double finalAmount=service.processOrder(order,discount,payment,total);
        System.out.println("Cần thanh toán: "+(long)finalAmount);
    }
}