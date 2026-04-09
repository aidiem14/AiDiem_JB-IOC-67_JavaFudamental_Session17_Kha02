package presentation;

import business.TaskBusiness;
import model.dto.TaskDTO;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainApp {
    private static Scanner sc = new Scanner(System.in);
    private static TaskBusiness business = new TaskBusiness();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== TO-DO LIST ===");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Liệt kê công việc");
            System.out.println("3. Cập nhật trạng thái");
            System.out.println("4. Xóa công việc");
            System.out.println("5. Tìm kiếm công việc");
            System.out.println("6. Thống kê công việc");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": add(); break;
                case "2": display(); break;
                case "3": updateStatus(); break;
                case "4": delete(); break;
                case "5": search(); break;
                case "6": statistics(); break;
                case "0": System.out.println("Tạm biệt!"); return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Lỗi: Không được để trống!");
        }
    }

    private static int inputInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
            }
        }
    }

    private static void add() {
        String name = inputString("Nhập tên công việc: ");
        String status = inputString("Nhập trạng thái (chưa hoàn thành / đã hoàn thành): ");
        // Đóng gói vào DTO và gửi xuống Business
        business.addTask(new TaskDTO(0, name, status));
        System.out.println("-> Thêm thành công!");
    }

    private static void display() {
        List<TaskDTO> list = business.getAllTasks();
        System.out.println("\n--- DANH SÁCH CÔNG VIỆC ---");
        if (list.isEmpty()) {
            System.out.println("Trống.");
            return;
        }
        for (TaskDTO t : list) {
            System.out.println(t.toString());
        }
    }

    private static void updateStatus() {
        int id = inputInt("Nhập ID công việc: ");
        String status = inputString("Nhập trạng thái mới: ");
        business.updateTaskStatus(id, status);
        System.out.println("-> Đã cập nhật!");
    }

    private static void delete() {
        int id = inputInt("Nhập ID công việc cần xóa: ");
        business.deleteTask(id);
        System.out.println("-> Đã xóa!");
    }

    private static void search() {
        String keyword = inputString("Nhập từ khóa: ");
        List<TaskDTO> list = business.searchTask(keyword);
        if (list.isEmpty()) {
            System.out.println("Không tìm thấy.");
            return;
        }
        for (TaskDTO t : list) {
            System.out.println(t.toString());
        }
    }

    private static void statistics() {
        Map<String, Long> stats = business.getStatistics();
        System.out.println("\n--- THỐNG KÊ ---");
        for (Map.Entry<String, Long> entry : stats.entrySet()) {
            System.out.println("Trạng thái: " + entry.getKey() + " | Số lượng: " + entry.getValue());
        }
    }
}
