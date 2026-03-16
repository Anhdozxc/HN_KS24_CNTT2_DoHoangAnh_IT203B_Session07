package Bai2;
import Bai2.discount.*;
import Bai2.service.OrderCalculator;
public class Main {
    public static void main(String[] args) {double total = 1000000;
        // PercentageDiscount 10%
        OrderCalculator calculator1 = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm: " + (long) calculator1.calculate(total));
        // FixedDiscount 50000
        OrderCalculator calculator2 = new OrderCalculator(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm: " + (long) calculator2.calculate(total));
        // NoDiscount
        OrderCalculator calculator3 = new OrderCalculator(new NoDiscount());
        System.out.println("Số tiền sau giảm: " + (long) calculator3.calculate(total));
        // HolidayDiscount 15%
        OrderCalculator calculator4 = new OrderCalculator(new HolidayDiscount());
        System.out.println("Số tiền sau giảm: " + (long) calculator4.calculate(total));
    }
}