package Ex06;

public class OrderService {
    private DiscountStrategy discountStrategy;
    private PaymentMethod paymentMethod;
    private NotificationService notificationService;

    // DIP: Nhận vào Abstract Factory, không phụ thuộc vào factory cụ thể nào
    public OrderService(SalesChannelFactory factory) {
        this.discountStrategy = factory.createDiscountStrategy();
        this.paymentMethod = factory.createPaymentMethod();
        this.notificationService = factory.createNotificationService();
    }

    public void processOrder(String productName, double price, int quantity) {
        double totalAmount = price * quantity;

        // 1. Giảm giá
        double finalAmount = discountStrategy.applyDiscount(totalAmount);

        // 2. Thanh toán
        paymentMethod.processPayment(finalAmount);

        // 3. Thông báo
        notificationService.sendNotification("Đơn hàng [" + productName + "] thành công!");
    }
}