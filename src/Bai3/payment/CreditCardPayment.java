package Bai3.payment;
public class CreditCardPayment implements CardPayable {
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + (long)amount + " - Thành công");
    }
}