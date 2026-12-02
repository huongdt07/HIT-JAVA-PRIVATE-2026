import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;

public class HitShop {
    private static final Customer currentCustomer =
            new Customer("C01", "Linh Nguyễn", "0900000001");

    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = -1;

        do {
            System.out.println("\\n====== HITSHOP - QUẢN LÝ ĐƠN HÀNG ======");
            System.out.println("1. Thêm mặt hàng");
            System.out.println("2. Xem danh sách đơn hàng");
            System.out.println("3. Sửa đơn hàng theo ID");
            System.out.println("4. Xóa đơn hàng theo ID");
            System.out.println("5. Kiểm tra sản phẩm có đắt không");
            System.out.println("6. Thanh toán đơn hàng");
            System.out.println("7. Lưu danh sách đơn hàng ra file");
            System.out.println("8. Đọc danh sách đơn hàng từ file");
            System.out.println("0. Thoát");
            System.out.println("==================");
            System.out.print("Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        try {
                            addOrder(sc);
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 2:
                        orderService.printOrders();
                        break;

                    case 3:
                        System.out.print("Nhập ID đơn hàng cần sửa: ");
                        String suaID = sc.nextLine();

                        try {
                            orderService.updateOrder(suaID);
                            System.out.println("Cập nhật đơn hàng thành công.");
                        } catch (IllegalArgumentException | java.util.NoSuchElementException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.print("Nhập ID đơn hàng cần xóa: ");
                        String xoaID = sc.nextLine();

                        try {
                            orderService.deleteOrder(xoaID);
                            System.out.println("Xóa đơn hàng thành công.");
                        } catch (java.util.NoSuchElementException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 5:
                        try {
                            checkExpensive(sc);
                        } catch (java.util.NoSuchElementException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 6:
                        payment(sc);
                        break;

                    case 7:
                        try {
                            OrderFileStore.writeOrders(orderService.getOrders());
                            System.out.println("Lưu danh sách đơn hàng thành công.");
                        } catch (IOException e) {
                            System.out.println("Không thể ghi file.");
                        }
                        break;

                    case 8:
                        try {
                            for (String line : OrderFileStore.readOrders()) {
                                System.out.println(line);
                            }
                        } catch (NoSuchFileException e) {
                            System.out.println("Không tìm thấy file orders.txt.");
                        } catch (IOException e) {
                            System.out.println("Không thể đọc file.");
                        }
                        break;

                    case 0:
                        System.out.println("Kết thúc.");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
            }

        } while (choice != 0);

        sc.close();
    }

    static void addOrder(Scanner sc) {
        System.out.println("=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn: ");

        int type = Integer.parseInt(sc.nextLine());

        if (type < 1 || type > 3) {
            throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
        }

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập tồn kho: ");
        int stock = Integer.parseInt(sc.nextLine());

        Product product;

        if (type == 1) {
            product = new GeneralProduct(id, name, price, stock);
        } else if (type == 2) {
            System.out.print("Nhập tên tác giả: ");
            String author = sc.nextLine();
            product = new Book(id, name, price, stock, author);
        } else {
            System.out.print("Nhập thương hiệu: ");
            String brand = sc.nextLine();
            product = new Cake(id, name, price, stock, brand);
        }

        System.out.print("Nhập số lượng mua: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng mua không hợp lệ.");
        }

        if (quantity > stock) {
            throw new IllegalArgumentException("Số lượng mua vượt quá tồn kho.");
        }

        Order order = new Order(currentCustomer, product, quantity);
        productService.addProduct(product);
        orderService.addOrder(order);

        System.out.println("Thêm đơn hàng thành công!");
    }

    static void checkExpensive(Scanner sc) {
        System.out.print("Nhập ID sản phẩm cần kiểm tra: ");
        String id = sc.nextLine();

        Product product = productService.findById(id);

        if (product.isExpensive()) {
            System.out.println("Sản phẩm đắt.");
        } else {
            System.out.println("Sản phẩm không đắt.");
        }
    }

    static void payment(Scanner sc) {
        System.out.print("Nhập ID đơn hàng cần thanh toán: ");
        String orderId = sc.nextLine();

        System.out.println("1. MoMo");
        System.out.println("2. HITBank");
        System.out.print("Chọn phương thức thanh toán: ");

        try {
            int choice = Integer.parseInt(sc.nextLine());
            PaymentService paymentService;

            if (choice == 1) {
                paymentService = new MoMoPaymentService();
            } else if (choice == 2) {
                paymentService = new BankPaymentService();
            } else {
                System.out.println("Lựa chọn không hợp lệ.");
                return;
            }

            System.out.println(paymentService.pay(orderId));
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn phải là số nguyên.");
        }
    }
}
