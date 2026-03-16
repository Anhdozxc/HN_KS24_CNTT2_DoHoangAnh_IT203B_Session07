package Bai6.discount;

public class MobileDiscount implements DiscountStrategy {

    public double apply(double total) {

        System.out.println("Áp dụng giảm giá 15% cho lần đầu");

        return total - (total * 15 / 100);
    }
}