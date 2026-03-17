package Ex06;

public class FirstTimeDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        double discount = amount * 0.15;
        System.out.println("Áp dụng giảm giá 15% (App lần đầu): " + (long)discount);
        return amount - discount;
    }
}