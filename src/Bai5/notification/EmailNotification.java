package Bai5.notification;

public class EmailNotification implements NotificationService {

    public void send(String message){
        System.out.println("Đã gửi email xác nhận");
    }
}