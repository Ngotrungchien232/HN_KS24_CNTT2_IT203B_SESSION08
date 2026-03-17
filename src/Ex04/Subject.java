package Ex04;

public interface Subject {
    void attach(Observer o); // Đăng ký
    void detach(Observer o); // Hủy đăng ký
    void notifyObservers();  // Phát thanh
}