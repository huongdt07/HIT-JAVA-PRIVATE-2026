import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class OrderServiceImpl implements OrderService {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Đơn hàng không hợp lệ.");
        }
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng mua không hợp lệ.");
        }
        orders.add(order);
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng trống.");
            return;
        }

        System.out.println("=== DANH SÁCH ĐƠN HÀNG ===");
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) {
        Order order = findOrderById(id);

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng mới: ");
        int quantity;

        try {
            quantity = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số lượng phải là số nguyên.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua không hợp lệ.");
        }
        if (quantity > order.getProduct().getStock()) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        order.setQuantity(quantity);
    }

    @Override
    public void deleteOrder(String id) {
        Order order = findOrderById(id);
        orders.remove(order);
    }

    private Order findOrderById(String id) {
        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id)) {
                return order;
            }
        }
        throw new NoSuchElementException("Không tìm thấy đơn hàng.");
    }

    @Override
    public List<Order> getOrders() {
        return orders;
    }
}
