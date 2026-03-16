package Bai6;
import Bai6.factory.*;
import Bai6.discount.*;
import Bai6.payment.*;
import Bai6.notification.*;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chọn kênh bán hàng");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS");
        int choice = sc.nextInt();
        SalesChannelFactory factory = null;
        if (choice == 1) {
            factory = new WebsiteFactory();
            System.out.println("Bạn đã chọn kênh Website");
        } else if (choice == 2) {
            factory = new MobileFactory();
            System.out.println("Bạn đã chọn kênh Mobile App");
        } else {
            factory = new POSFactory();
            System.out.println("Bạn đã chọn kênh POS");
        }
        DiscountStrategy discount = factory.createDiscount();

        PaymentMethod payment = factory.createPayment();

        NotificationService notification = factory.createNotification();
        double total = 10000000;
        double finalAmount = discount.apply(total);
        payment.pay(finalAmount);
        notification.send("Đơn hàng thành công");
    }
}