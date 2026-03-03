import java.util.Stack;

class MedicationProcessChecker {
    private Stack<String> stack;

    public MedicationProcessChecker() {
        this.stack = new Stack<>();
    }


    public boolean checkProcess(String[] actions) {
        reset();

        for (int i = 0; i < actions.length; i++) {
            String action = actions[i].toUpperCase();

            if (action.equals("PUSH")) {
                stack.push("Thuốc");
                System.out.println("Thao tác " + (i + 1) + ": [PUSH] - Đang phát thuốc...");
            }
            else if (action.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Lỗi tại thao tác " + (i + 1) + ": Thao tác [POP] không hợp lệ vì không có thuốc nào đang chờ hoàn tất!");
                    return false;
                }
                stack.pop();
                System.out.println("Thao tác " + (i + 1) + ": [POP]  - Hoàn tất một đơn thuốc.");
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Lỗi: Ca trực kết thúc nhưng còn " + stack.size() + " đơn thuốc chưa hoàn tất (Thiếu POP)!");
            return false;
        }

        return true;
    }

    public void reset() {
        stack.clear();
    }
}

public class Bai3 {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        System.out.println("--- KIỂM TRA CA TRỰC 1 ---");
        String[] case1 = {"PUSH", "PUSH", "POP", "POP"};
        printResult(checker.checkProcess(case1));

        System.out.println("\n--- KIỂM TRA CA TRỰC 2 ---");
        String[] case2 = {"PUSH", "POP", "POP"};
        printResult(checker.checkProcess(case2));

        System.out.println("\n--- KIỂM TRA CA TRỰC 3 ---");
        String[] case3 = {"PUSH", "PUSH", "POP"};
        printResult(checker.checkProcess(case3));
    }

    private static void printResult(boolean isValid) {
        if (isValid) {
            System.out.println("=> KẾT LUẬN: Quy trình HỢP LỆ.");
        } else {
            System.out.println("=> KẾT LUẬN: Quy trình KHÔNG HỢP LỆ.");
        }
    }
}