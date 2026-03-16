package Bai3;
import Bai3.payment.*;
import Bai3.service.PaymentProcessor;
public class Main {
    public static void main(String[] args) {
        // COD
        PaymentProcessor processor1 = new PaymentProcessor(new CODPayment());
        processor1.process(500000);
        // Credit Card
        PaymentProcessor processor2 = new PaymentProcessor(new CreditCardPayment());
        processor2.process(1000000);
        // MoMo
        PaymentProcessor processor3 = new PaymentProcessor(new MomoPayment());
        processor3.process(750000);
        // Kiểm tra LSP
        // thay CreditCard bằng Momo vẫn chạy bình thường
        PaymentMethod payment = new MomoPayment();

        PaymentProcessor processor4 = new PaymentProcessor(payment);
        processor4.process(300000);
    }
}