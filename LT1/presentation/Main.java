package Ss15Rikke.LT1.presentation;

import Ss15Rikke.LT1.model.Movie;
import Ss15Rikke.LT1.model.MovieManager;

import java.sql.SQLOutput;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieManager<Movie> manager = new MovieManager<>();

        Scanner sc = new Scanner(System.in);
        int choice =0;
        do {
            System.out.println("""
                    ====================MENU===============
                    1.Thêm phim
                    2.Sửa phim
                    3.Xóa phim
                    4.Hiển thị phim
                    5.Tìm kiếm phim theo tên
                    6.Lọc phim theo rating
                    7.Thoát 
                    """);

            try {
                System.out.println("Nhập lựa chọn");
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        try{
                        System.out.println("Nhập ID phim mới: ");
                        String ID = sc.nextLine();
                        System.out.println("Nhập tiêu đề phim mới: ");
                        String title = sc.nextLine();
                        System.out.println("Nhập dạo diễn phim mới: ");
                        String director = sc.nextLine();
                        System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                        LocalDate releaseDate = LocalDate.parse(sc.nextLine());
                        System.out.println("Nhập rating: ");
                        Double rating = Double.parseDouble(sc.nextLine());

                        manager.addMovie(new Movie(ID,title,director,releaseDate,rating));
                        } catch (DateTimeException e) {
                            System.out.println("Sai định dạng ngày! Đúng định dạng yyyy-MM-dd");
                        } catch (NumberFormatException e) {
                            System.out.println("Rating phải là số");
                        }
                        break;
                    case 2:
                        if(manager.isEmpty()) {
                            System.out.println("Danh sách trống!");
                            break;
                        }
                        try {
                            manager.displayMoivie();
                            System.out.print("Nhập ID phim cần sửa: ");
                            String updateId = sc.nextLine();

                            System.out.print("Nhập tiêu đề mới: ");
                            String newTitle = sc.nextLine();

                            System.out.print("Nhập đạo diễn mới: ");
                            String newDirector = sc.nextLine();

                            System.out.print("Nhập ngày phát hành mới (yyyy-MM-dd): ");
                            LocalDate newDate = LocalDate.parse(sc.nextLine());

                            System.out.print("Nhập rating mới: ");
                            double newRating = Double.parseDouble(sc.nextLine());

                            Movie newMovie = new Movie(updateId,newTitle,newDirector,newDate,newRating);
                            manager.updateMovie(updateId,newMovie);

                        } catch (DateTimeException e) {
                            System.out.println("Sai định dạng ngày!");
                        } catch (NumberFormatException e) {
                            System.out.println("Rating không phải là số!");
                        }
                        break;
                    case 3:
                        if(manager.isEmpty()) {
                            System.out.println("Danh sách trống!");
                            break;
                        }
                        System.out.println("Nhập ID cần xóa: ");
                        String deleteID = sc.nextLine();
                        manager.deleteMovie(deleteID);
                        break;
                    case 4:
                        manager.displayMoivie();
                        break;
                    case 5:
                        System.out.println("Nhập tên phim cần tìm kiếm: ");
                        String searchPhim = sc.nextLine();
                        manager.searchMovie(searchPhim);
                        break;
                    case 6:
                        try {
                            System.out.println("Nhập rating tối thiểu: ");
                            Double minrating = Double.parseDouble(sc.nextLine());

                            manager.filterMovie(minrating);
                        }catch (NumberFormatException e){
                            System.out.println("Rating phải là số!");
                        }
                        break;
                    case 7:
                        System.out.println("Thoát");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                        break;
                }
            }catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
            }
        } while (choice != 7);

    }
}
