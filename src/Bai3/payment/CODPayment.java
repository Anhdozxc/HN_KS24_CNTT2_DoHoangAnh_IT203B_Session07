package Bai3.payment;
public class CODPayment implements CODPayable {
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán COD: " + (long)amount + " - Thành công");
    }
}