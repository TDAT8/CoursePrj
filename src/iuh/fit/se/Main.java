package iuh.fit.se;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CourseList cl = new CourseList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm khóa học");
            System.out.println("2. Xóa khóa học");
            System.out.println("3. Tìm khóa học");
            System.out.println("4. Hiển thị danh sách");
            System.out.println("5. Sắp xếp theo tên");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Mã khóa học (VD: CSC101): ");
                        String id = sc.nextLine();
                        System.out.print("Tên khóa học: ");
                        String name = sc.nextLine();
                        System.out.print("Số tín chỉ: ");
                        int credit = Integer.parseInt(sc.nextLine());
                        Course c = new Course(id, name, credit);
                        if (cl.addCourse(c))
                            System.out.println("Thêm thành công.");
                        else
                            System.out.println("Mã đã tồn tại.");
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Nhập mã KH cần xóa: ");
                    String idDel = sc.nextLine();
                    if (cl.removeCourse(idDel))
                        System.out.println("Đã xóa.");
                    else
                        System.out.println("Không tìm thấy.");
                    break;
                case 3:
                    System.out.print("Nhập mã KH cần tìm: ");
                    String idFind = sc.nextLine();
                    Course found = cl.findCourse(idFind);
                    if (found != null)
                        System.out.println("Tìm thấy: " + found);
                    else
                        System.out.println("Không có.");
                    break;
                case 4:
                    cl.showAll();
                    break;
                case 5:
                    cl.sortByName();
                    System.out.println("Đã sắp xếp.");
                    break;
                case 0:
                    System.out.println("Thoát.");
                    break;
                default:
                    System.out.println("Chọn sai.");
            }
        } while (choice != 0);

        sc.close();
    }
}