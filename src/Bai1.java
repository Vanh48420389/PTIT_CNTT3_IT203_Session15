import java.util.Stack;

class EditAction {
    private String description;
    private String time;

    public EditAction(String description, String time) {
        this.description = description;
        this.time = time;
    }

    // Getters
    public String getDescription() { return description; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return "[" + time + "] " + description;
    }
}

class MedicalRecordHistory {
    private Stack<EditAction> history;

    public MedicalRecordHistory() {
        this.history = new Stack<>();
    }

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println(">> Đã thêm: " + action.getDescription());
    }

    public EditAction undoEdit() {
        if (isEmpty()) {
            System.out.println("!! Không có dữ liệu để Undo.");
            return null;
        }
        EditAction removed = history.pop();
        System.out.println("<< Đã hoàn tác: " + removed.getDescription());
        return removed;
    }

    public EditAction getLatestEdit() {
        if (isEmpty()) return null;
        return history.peek();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        System.out.println("\n--- TRẠNG THÁI STACK HIỆN TẠI ---");
        if (isEmpty()) {
            System.out.println("(Trống)");
        } else {
            // Duyệt từ trên xuống (LIFO)
            for (int i = history.size() - 1; i >= 0; i--) {
                String prefix = (i == history.size() - 1) ? " [TOP] -> " : "        ";
                System.out.println(prefix + history.get(i));
            }
        }
        System.out.println("--------------------------------\n");
    }
}

public class Bai1 {
    public static void main(String[] args) {
        MedicalRecordHistory manager = new MedicalRecordHistory();

        manager.addEdit(new EditAction("Kê đơn Aspirin", "08:00"));
        manager.addEdit(new EditAction("Thay đổi nhịp tim: 80bpm", "08:15"));
        manager.addEdit(new EditAction("Cập nhật chẩn đoán: Viêm họng", "08:30"));

        manager.displayHistory();

        EditAction latest = manager.getLatestEdit();
        System.out.println("Kiểm tra chỉnh sửa gần nhất: " + (latest != null ? latest : "Không có"));

        manager.undoEdit();
        manager.undoEdit();

        manager.displayHistory();

        manager.addEdit(new EditAction("Cập nhật chẩn đoán: Cảm cúm", "09:00"));
        manager.displayHistory();
    }
}