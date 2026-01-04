import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderManagement {
    public static void main(String[] args) {
        // 1. Khởi tạo dữ liệu: Tạo danh sách 5 đơn hàng
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, "Anh Tuấn", LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 15)));
        orders.add(new Order(2, "Chị Lan", LocalDate.of(2025, 3, 12), null)); // Chưa giao
        orders.add(new Order(3, "Anh Bình", LocalDate.of(2025, 3, 18), LocalDate.of(2025, 3, 20)));
        orders.add(new Order(4, "Chị Mai", LocalDate.of(2025, 3, 15), LocalDate.of(2025, 3, 22)));
        orders.add(new Order(5, "Anh Dũng", LocalDate.of(2025, 3, 20), null)); // Chưa giao

        // 2. Liệt kê các đơn hàng ĐÃ được giao
        System.out.println("--- CÁC ĐƠN HÀNG ĐÃ GIAO ---");
        List<Order> delivered = orders.stream()
                .filter(o -> o.getDeliveryDate().isPresent()) // Lọc đơn đã giao
                .toList();
        printOrders(delivered);

        // 3. Liệt kê các đơn hàng CHƯA được giao
        System.out.println("\n--- CÁC ĐƠN HÀNG CHƯA GIAO ---");
        List<Order> notDelivered = orders.stream()
                .filter(o -> o.getDeliveryDate().isEmpty()) // Lọc đơn chưa giao
                .toList();
        printOrders(notDelivered);

        // 4. Đếm số đơn hàng đã giao trong khoảng 2025-03-17 đến 2025-03-23
        LocalDate start = LocalDate.of(2025, 3, 17);
        LocalDate end = LocalDate.of(2025, 3, 23);

        long count = orders.stream()
                .filter(o -> o.getDeliveryDate().isPresent())
                .filter(o -> {
                    LocalDate date = o.getDeliveryDate().get();
                    return (date.isEqual(start) || date.isAfter(start)) &&
                            (date.isEqual(end) || date.isBefore(end));
                })
                .count(); // Sử dụng count() để đếm

        System.out.println("\nSố đơn hàng đã giao từ " + start + " đến " + end + " là: " + count);
    }

    // Hàm in thông tin danh sách đơn hàng theo format chuẩn
    public static void printOrders(List<Order> orderList) {
        orderList.forEach(o -> System.out.println(o.toDisplayString()));
    }
}