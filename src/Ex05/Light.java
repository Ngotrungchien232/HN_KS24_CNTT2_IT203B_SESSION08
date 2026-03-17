package Ex05;

public class Light {
    private String status = "Đang bật";

    public void turnOff() {
        status = "Tắt";
        System.out.println("Đèn: " + status);
    }
    public String getStatus() { return status; }
}