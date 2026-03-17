package Ex06;

public class WebsiteDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        double discount = amount * 0.10;
        System.out.println("Áp dụng giảm giá 10% (Website): " + (long)discount);
        return amount - discount;
    }
}