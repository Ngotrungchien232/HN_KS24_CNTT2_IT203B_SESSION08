package Ex05;

public class Fan implements Observer {
    private String status = "Đang dừng";

    public void setLowSpeed() {
        status = "Chạy tốc độ THẤP";
        System.out.println("Quạt: " + status);
    }

    public void setHighSpeed() {
        status = "Chạy tốc độ MẠNH";
        System.out.println("Quạt: " + status);
    }

    @Override
    public void update(int temperature) {
        if (temperature >= 30) {
            System.out.println("   -> [Auto] Quạt phát hiện nhiệt độ cao, tự động tăng tốc!");
            setHighSpeed();
        }
    }

    public String getStatus() { return status; }
}