package Ex04;

public class Humidifier implements Observer {
    public Humidifier() {
        System.out.println("Máy tạo ẩm: Đã đăng ký");
    }

    @Override
    public void update(int temperature) {
        System.out.println("   -> Máy tạo ẩm: Tự động điều chỉnh độ ẩm cho nhiệt độ " + temperature + "°C");
    }
}