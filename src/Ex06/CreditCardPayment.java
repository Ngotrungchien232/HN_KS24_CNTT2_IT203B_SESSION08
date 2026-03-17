package Ex06;

public class CreditCardPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + (long)amount);
    }
}