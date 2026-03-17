package Ex06;

public class MomoPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + (long)amount);
    }
}