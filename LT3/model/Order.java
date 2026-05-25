package Ss15Rikke.LT3.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products = new ArrayList<>();

    public Order() {

    }

    public Order(int orderId) {
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public List<Product> getProducts() {
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProductToOrder(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mã Đơn Hàng: ").append(orderId);
        sb.append("--- Danh sách sản phẩm mua ---\n");
        if (products.isEmpty()) {
            sb.append("Chưa có sản phẩm nào trong đơn hàng này");
        } else {
            for (Product p : products) {
                sb.append("   + ").append(p);
            }
        }
        sb.append(String.format("Tổng Tiền Đơn Hàng: %,.2f", calculateTotal()));
        return sb.toString();
    }
}
