import java.util.LinkedList;
import java.util.Queue;

class Patient {
    private String id;
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return "ID: " + id + " | Tên: " + name + " | Tuổi: " + age;
    }
}

class PatientQueue {
    private Queue<Patient> queue;

    public PatientQueue() {
        this.queue = new LinkedList<>();
    }

    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println(">> Đã tiếp nhận bệnh nhân: " + p.getName());
    }

    public Patient callNextPatient() {
        if (isEmpty()) {
            System.out.println("!! Hiện không có bệnh nhân nào đang chờ.");
            return null;
        }
        Patient next = queue.poll();
        System.out.println("<< Mời bệnh nhân: " + next.getName() + " vào phòng khám.");
        return next;
    }

    public Patient peekNextPatient() {
        if (isEmpty()) return null;
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        System.out.println("\n--- DANH SÁCH BỆNH NHÂN ĐANG CHỜ (FIFO) ---");
        if (isEmpty()) {
            System.out.println("(Trống)");
        } else {
            int count = 1;
            for (Patient p : queue) {
                String prefix = (count == 1) ? " [ĐẦU HÀNG] -> " : "              ";
                System.out.println(count + "." + prefix + p);
                count++;
            }
        }
        System.out.println("-------------------------------------------\n");
    }
}

public class Bai2 {
    public static void main(String[] args) {
        PatientQueue clinic = new PatientQueue();

        clinic.addPatient(new Patient("BN001", "Nguyễn Văn A", 30));
        clinic.addPatient(new Patient("BN002", "Trần Thị B", 25));
        clinic.addPatient(new Patient("BN003", "Lê Văn C", 50));

        clinic.displayQueue();

        Patient next = clinic.peekNextPatient();
        if (next != null) {
            System.out.println("Người tiếp theo sẽ được khám là: " + next.getName());
        }

        clinic.callNextPatient();
        clinic.callNextPatient();

        clinic.displayQueue();

        clinic.addPatient(new Patient("BN004", "Phạm Văn D", 18));
        clinic.displayQueue();
    }
}