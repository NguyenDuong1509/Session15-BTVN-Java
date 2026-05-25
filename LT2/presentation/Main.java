package Ss15Rikke.LT2.presentation;

import Ss15Rikke.LT2.model.Subject;
import Ss15Rikke.LT2.model.SubjectManager;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SubjectManager<Subject> manager = new SubjectManager<>();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("""
                    ====================MENU===============
                    1. Hiển thị danh sách môn học
                    2. Thêm môn học
                    3. Xóa môn học theo mã
                    4. Tìm kiếm môn học theo tên
                    5. Lọc môn học theo tín chỉ (> 3)
                    6. Thoát
                    """);

            try {
                System.out.println("Nhập lựa chọn:");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        manager.displaySubject();
                        break;

                    case 2:
                        try {
                            System.out.println("Nhập mã môn học: ");
                            String code = sc.nextLine();
                            System.out.println("Nhập tên môn học: ");
                            String name = sc.nextLine();
                            System.out.print("Nhập ngày bắt đầu (yyyy-MM-dd): ");
                            LocalDate startDate = LocalDate.parse(sc.nextLine());
                            System.out.println("Nhập số tín chỉ: ");
                            int credits = Integer.parseInt(sc.nextLine());

                            if (credits < 0 || credits > 10) {
                                throw new IllegalArgumentException("Số tín chỉ phải từ 0 đến 10!");
                            }
                            manager.addSubject(new Subject(code, name, credits, startDate));
                        } catch (DateTimeException e) {
                            System.out.println("Sai định dạng ngày! Đúng định dạng yyyy-MM-dd");
                        } catch (NumberFormatException e) {
                            System.out.println("Số tín chỉ phải là số nguyên");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi ngoại lệ: " + e.getMessage());
                        }
                        break;

                    case 3:
                        if (manager.isEmpty()) {
                            System.out.println("Danh sách trống!");
                            break;
                        }
                        System.out.println("Nhập mã môn học cần xóa: ");
                        String deleteCode = sc.nextLine();
                        manager.deleteSubject(deleteCode);
                        break;

                    case 4:
                        System.out.println("Nhập tên môn học cần tìm kiếm: ");
                        String searchName = sc.nextLine();
                        manager.searchSubject(searchName);
                        break;

                    case 5:
                        System.out.println("\n--- Các môn học có số tín chỉ > 3 ---");
                        manager.filterSubject(3);
                        break;

                    case 6:
                        System.out.println("Thoát");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        } while (choice != 6);
    }
}
