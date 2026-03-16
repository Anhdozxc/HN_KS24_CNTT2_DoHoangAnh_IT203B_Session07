package Bai6.factory;

import Bai6.discount.*;
import Bai6.payment.*;
import Bai6.notification.*;

public class MobileFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {

        return new MobileDiscount();
    }

    public PaymentMethod createPayment() {

        return new MomoPayment();
    }

    public NotificationService createNotification() {

        return new PushNotification();
    }
}