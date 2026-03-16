package Bai6.factory;

import Bai6.discount.*;
import Bai6.payment.*;
import Bai6.notification.*;

public class POSFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {

        return new POSDiscount();
    }

    public PaymentMethod createPayment() {

        return new CashPayment();
    }

    public NotificationService createNotification() {

        return new PrintNotification();
    }
}