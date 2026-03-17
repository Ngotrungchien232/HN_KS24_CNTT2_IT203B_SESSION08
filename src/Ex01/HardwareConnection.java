package Ex01;
// quản lí kết nối
public class HardwareConnection {
    // 1. Biến static lưu trữ instance duy nhất
    private static HardwareConnection instance;
    private boolean isConnected = false;

    // 2. Private constructor: Cấm khởi tạo bằng 'new' từ bên ngoài
    private HardwareConnection() {
    }

    // 3. Cung cấp cổng truy cập toàn cục
    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }

    public void connect() {
        if (!isConnected) {
            System.out.println("HardwareConnection: Đã kết nối phần cứng.");
            isConnected = true;
        }
        // Nếu đã kết nối rồi thì không in gì thêm (theo đúng yêu cầu đề bài)
    }

    public void disconnect() {
        if (isConnected) {
            System.out.println("HardwareConnection: Đã ngắt kết nối phần cứng.");
            isConnected = false;
        }
    }
}