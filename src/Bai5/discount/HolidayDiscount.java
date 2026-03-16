package Bai5.discount;

public class HolidayDiscount implements DiscountStrategy {

    public double apply(double total){
        return total-(total*15/100);
    }
}