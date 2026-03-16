package Bai6.discount;

public class WebsiteDiscount implements DiscountStrategy {

    public double apply(double total) {

        System.out.println("Áp dụng giảm giá 10% cho đơn hàng website");

        return total - (total * 10 / 100);
    }
}