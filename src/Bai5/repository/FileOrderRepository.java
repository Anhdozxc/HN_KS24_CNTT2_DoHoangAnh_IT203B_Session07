package Bai5.repository;

import Bai5.model.Order;

public class FileOrderRepository implements OrderRepository {

    public void save(Order order){
        System.out.println("Đã lưu đơn hàng "+order.getId());
    }
}