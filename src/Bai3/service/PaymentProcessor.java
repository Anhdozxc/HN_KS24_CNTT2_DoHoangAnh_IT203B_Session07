package Bai3.service;
import Bai3.payment.PaymentMethod;
public class PaymentProcessor {
    private PaymentMethod paymentMethod;
    public PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    public void process(double amount) {
        paymentMethod.pay(amount);
    }
}