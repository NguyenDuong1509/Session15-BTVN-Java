package Ss15Rikke.LT3.presentation;

import Ss15Rikke.LT3.model.Order;
import Ss15Rikke.LT3.model.Product;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>();
        Map<String, Order> orderMap = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("""
                    ==================== MENU ====================
                    1. Thêm sản phẩm
                    2. Xóa sản phẩm
                    3. Hiển thị sản phẩm
                    4. Tạo đơn hàng
                    5. Thêm sản phẩm vào đơn hàng
                    6. Hiển thị đơn hàng
                    0. Thoát
                    """);
            try {
                System.out.println("Lựa chọn của bạn:");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        try {
                            System.out.println("Nhập mã sản phẩm (ID):");
                            int id = Integer.parseInt(sc.nextLine());
                            System.out.println("Nhập tên sản phẩm:");
                            String name = sc.nextLine();
                            System.out.println("Nhập giá sản phẩm:");
                            double price = Double.parseDouble(sc.nextLine());


                            if (price <= 0) {
                                throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0!");
                            }
                            productList.add(new Product(id, name, price));
                            System.out.println("Thêm sản phẩm mới thành công!");
                        } catch (NumberFormatException e) {
                            System.out.println("Lỗi: ID hoặc Giá sản phẩm bắt buộc phải nhập số!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi ngoại lệ: " + e.getMessage());
                        }
                        break;

                    case 2:
                        if (productList.isEmpty()) {
                            System.out.println("Danh sách sản phẩm trống!");
                            break;
                        }
                        try {
                            System.out.println("Nhập mã sản phẩm cần xóa:");
                            int deleteId = Integer.parseInt(sc.nextLine());
                            boolean find = false;
                            for (Product p : productList) {
                                if (p.getId() == deleteId) {
                                    productList.remove(p);
                                    System.out.println("Xóa sản phẩm thành công!");
                                    find = true;
                                    break;
                                }
                            }
                            if (!find) {
                                throw new IllegalArgumentException("Không tồn tại sản phẩm ID: " + deleteId);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Mã sản phẩm phải nhập vào là số!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi ngoại lệ: " + e.getMessage());
                        }
                        break;

                    case 3:
                        if (productList.isEmpty()) {
                            System.out.println("Danh sách sản phẩm trống!");
                            break;
                        }
                        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
                        for (Product p : productList) {
                            System.out.println(p);
                        }
                        break;

                    case 4:
                        try {
                            System.out.println("Nhập mã đơn hàng muốn tạo:");
                            String orderKey = sc.nextLine();
                            System.out.println("Nhập ID đơn hàng:");
                            int orderId = Integer.parseInt(sc.nextLine());

                            if (orderMap.containsKey(orderKey)) {
                                System.out.println("Mã đơn hàng này đã tồn tại trong hệ thống!");
                            } else {
                                orderMap.put(orderKey, new Order(orderId));
                                System.out.println("Tạo đơn hàng mới thành công!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Lỗi: ID đơn hàng phải nhập bằng số!");
                        }
                        break;

                    case 5:
                        if (orderMap.isEmpty()) {
                            System.out.println("Hệ thống chưa có đơn hàng nào!");
                            break;
                        }
                        if (productList.isEmpty()) {
                            System.out.println("Không có sản phẩm nào để thêm!");
                            break;
                        }

                        System.out.println("Nhập mã đơn hàng cần thêm sản phẩm:");
                        String keyAdd = sc.nextLine();
                        if (!orderMap.containsKey(keyAdd)) {
                            System.out.println("Đơn hàng mã này không tồn tại!");
                            break;
                        }

                        try {
                            System.out.println("Nhập mã ID sản phẩm muốn thêm vào:");
                            int prodId = Integer.parseInt(sc.nextLine());

                            Product selectedProduct = null;
                            for (Product p : productList) {
                                if (p.getId() == prodId) {
                                    selectedProduct = p;
                                    break;
                                }
                            }

                            if (selectedProduct == null) {
                                System.out.println("Không tìm thấy sản phẩm nào có ID này trong hệ thống");
                            } else {
                                Order order = orderMap.get(keyAdd);
                                order.addProductToOrder(selectedProduct);
                                System.out.println("Thêm sản phẩm vào đơn hàng thành công!");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("ID sản phẩm phải nhập số!");
                        }
                        break;

                    case 6:
                        try {
                            System.out.println("Nhập mã đơn hàng cần hiển thị:");
                            String keyShow = sc.nextLine();
                            if (!orderMap.containsKey(keyShow)) {
                                throw new IllegalArgumentException("Không thể hiển thị! Đơn hàng mang mã '" + keyShow + "' không tồn tại.");
                            }
                            Order order = orderMap.get(keyShow);
                            System.out.println(order);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi ngoại lệ: " + e.getMessage());
                        }
                        break;

                    case 0:
                        System.out.println("Đang thoát chương trình");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại từ 0-6.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        } while (choice != 0);
    }
}
