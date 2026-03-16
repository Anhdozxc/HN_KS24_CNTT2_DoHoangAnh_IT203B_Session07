package Bai6.factory;

import Bai6.discount.DiscountStrategy;
import Bai6.payment.PaymentMethod;
import Bai6.notification.NotificationService;

public interface SalesChannelFactory {

    DiscountStrategy createDiscount();

    PaymentMethod createPayment();

    NotificationService createNotification();
}