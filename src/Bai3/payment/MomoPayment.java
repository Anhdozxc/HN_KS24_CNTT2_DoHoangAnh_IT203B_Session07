package Bai3.payment;
public class MomoPayment implements EWalletPayable {
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + (long)amount + " - Thành công");
    }
}