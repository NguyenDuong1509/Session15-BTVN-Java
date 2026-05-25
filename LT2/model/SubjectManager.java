package Ss15Rikke.LT2.model;

import java.util.ArrayList;
import java.util.List;


public class SubjectManager<T extends Subject> {
    private ArrayList<T> subjectList = new ArrayList<>();

    public void addSubject(T subject) {
        subjectList.add(subject);
        System.out.println("Thêm môn học thành công!");
    }

    public void deleteSubject(String code) {
        for (T s : subjectList) {
            if (s.getCode().equalsIgnoreCase(code)) {
                subjectList.remove(s);
                System.out.println("Xóa môn học thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy môn học có mã " + code);
    }
    public void displaySubject() {
        if (subjectList.isEmpty()) {
            System.out.println("Danh sách môn học trống!");
            return;
        }
        for (T s : subjectList) {
            System.out.println(s);
        }
    }

    public void searchSubject(String name) {
        boolean find = false;
        for (T s : subjectList) {
            // Dùng contains để tìm kiếm gần đúng (chứa từ khóa)
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(s);
                find = true;
            }
        }
        if (!find) {
            System.out.println("Không có môn học phù hợp");
        }
    }

    public void filterSubject(int minCredits) {
        boolean find = false;
        for (T s : subjectList) {
            if (s.getCredits() > minCredits) {
                System.out.println(s);
                find = true;
            }
        }
        if (!find) {
            System.out.println("Không có môn học nào thỏa mãn điều kiện.");
        }
    }

    public boolean isEmpty() {
        return subjectList.isEmpty();
    }
}