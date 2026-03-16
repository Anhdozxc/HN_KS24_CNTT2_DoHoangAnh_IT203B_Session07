package Bai5.service;

import Bai5.model.Order;
import Bai5.model.OrderItem;

public class InvoiceGenerator {

    public double printInvoice(Order order){

        double total=0;

        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("Khách: "+order.getCustomer().getName());

        for(OrderItem item:order.getItems()){

            double money=item.getTotal();

            System.out.println(
                    item.getProduct().getName()+
                            " - Số lượng: "+item.getQuantity()+
                            " - Thành tiền: "+(long)money);

            total+=money;
        }

        System.out.println("Tổng tiền: "+(long)total);

        return total;
    }
}