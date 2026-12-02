import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductServiceImpl implements ProductService {
    private List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không hợp lệ.");
        }
        if (product.getId() == null || product.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sản phẩm không được để trống.");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống.");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0.");
        }
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Tồn kho không hợp lệ.");
        }

        for (Product item : products) {
            if (item.getId().equalsIgnoreCase(product.getId())) {
                throw new IllegalArgumentException("Mã sản phẩm đã tồn tại.");
            }
        }

        products.add(product);
    }

    @Override
    public Product findById(String id) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                return product;
            }
        }
        throw new NoSuchElementException("Không tìm thấy sản phẩm.");
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }
}
