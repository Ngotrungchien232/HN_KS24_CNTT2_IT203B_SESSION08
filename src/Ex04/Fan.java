package Ex04;

public class Fan implements Observer {
    public Fan() {
        System.out.println("Quạt: Đã đăng ký nhận thông báo");
    }

    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("   -> Quạt: Nhiệt độ thấp, tự động TẮT");
        } else if (temperature >= 20 && temperature <= 25) {
            System.out.println("   -> Quạt: Nhiệt độ vừa, chạy tốc độ TRUNG BÌNH");
        } else {
            System.out.println("   -> Quạt: Nhiệt độ cao, chạy tốc độ MẠNH");
        }
    }
}