package Bai6.factory;

import Bai6.discount.*;
import Bai6.payment.*;
import Bai6.notification.*;

public class WebsiteFactory implements SalesChannelFactory {

    public DiscountStrategy createDiscount() {

        return new WebsiteDiscount();
    }

    public PaymentMethod createPayment() {

        return new CreditCardPayment();
    }

    public NotificationService createNotification() {

        return new EmailNotification();
    }
}