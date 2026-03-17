package Ex06;

class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        System.out.println("Kiosk không áp dụng giảm giá."); return amount;
    }
}

class VNPayPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Xử lý thanh toán VNPay QR: " + (long)amount);
    }
}

class SMSNotification implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Gửi SMS: " + message);
    }
}

public class KioskFactory implements SalesChannelFactory {
    @Override
    public DiscountStrategy createDiscountStrategy() { return new NoDiscount(); }
    @Override
    public PaymentMethod createPaymentMethod() { return new VNPayPayment(); }
    @Override
    public NotificationService createNotificationService() { return new SMSNotification(); }
}