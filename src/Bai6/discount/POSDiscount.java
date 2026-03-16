package Bai6.discount;

public class POSDiscount implements DiscountStrategy {

    public double apply(double total) {

        System.out.println("Giảm giá 5% cho khách hàng tại cửa hàng");

        return total - (total * 5 / 100);
    }
}