import java.time.LocalDate;
import java.util.Optional;

public class Order {
    private int id;
    private String customerName;
    private LocalDate createdDate;
    private Optional<LocalDate> deliveryDate; //

    // Constructor rỗng
    public Order() {}

    // Constructor đầy đủ tham số
    public Order(int id, String customerName, LocalDate createdDate, LocalDate deliveryDate) {
        this.id = id;
        this.customerName = customerName;
        this.createdDate = createdDate;
        // Sử dụng Optional.ofNullable để xử lý ngày giao hàng có thể null
        this.deliveryDate = Optional.ofNullable(deliveryDate);
    }

    // Getters và Setters
    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public LocalDate getCreatedDate() { return createdDate; }
    public Optional<LocalDate> getDeliveryDate() { return deliveryDate; }

    // Phương thức hiển thị thông tin theo format
    public String toDisplayString() {
        String deliveryStr = deliveryDate
                .map(LocalDate::toString)
                .orElse("Chưa giao"); // Nếu không có ngày giao thì ghi "Chưa giao"

        return String.format("ID: %d | Tên KH: %-10s | Ngày đặt: %s | Ngày giao: %s",
                id, customerName, createdDate, deliveryStr);
    }
}