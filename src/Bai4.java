import java.util.PriorityQueue;
import java.util.Comparator;

class EmergencyPatient {
    private String id;
    private String name;
    private int priority;
    private long arrivalTime;

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrivalTime = System.nanoTime();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getPriority() { return priority; }
    public long getArrivalTime() { return arrivalTime; }

    @Override
    public String toString() {
        String type = (priority == 1) ? "CẤP CỨU" : "Thường";
        return "[" + type + "] ID: " + id + " | Tên: " + name;
    }
}

class EmergencyQueue {
    private PriorityQueue<EmergencyPatient> queue;

    public EmergencyQueue() {
        this.queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {
                if (p1.getPriority() != p2.getPriority()) {
                    return Integer.compare(p1.getPriority(), p2.getPriority());
                }
                return Long.compare(p1.getArrivalTime(), p2.getArrivalTime());
            }
        });
    }

    public void addPatient(EmergencyPatient p) {
        queue.add(p);
        System.out.println("Tiếp nhận: " + p.getName() + " (" + (p.getPriority() == 1 ? "Cấp cứu" : "Thường") + ")");
    }

    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân chờ.");
            return null;
        }
        EmergencyPatient next = queue.poll();
        System.out.println(">> Mời bệnh nhân: " + next.getName() + " vào khám.");
        return next;
    }

    public void displayQueue() {
        System.out.println("\n--- DANH SÁCH HÀNG ĐỢI ƯU TIÊN ---");
        if (queue.isEmpty()) {
            System.out.println("(Trống)");
        } else {
            PriorityQueue<EmergencyPatient> temp = new PriorityQueue<>(queue.comparator());
            temp.addAll(queue);
            while (!temp.isEmpty()) {
                System.out.println(temp.poll());
            }
        }
        System.out.println("----------------------------------\n");
    }
}

public class Bai4 {
    public static void main(String[] args) {
        EmergencyQueue emergencyRoom = new EmergencyQueue();

        emergencyRoom.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn Thường", 2));
        emergencyRoom.addPatient(new EmergencyPatient("CC01", "Trần Cấp Cứu", 1));
        emergencyRoom.addPatient(new EmergencyPatient("BN02", "Lê Văn Thường", 2));
        emergencyRoom.addPatient(new EmergencyPatient("CC02", "Phạm Cấp Cứu", 1));

        emergencyRoom.displayQueue();

        emergencyRoom.callNextPatient();
        emergencyRoom.callNextPatient();
        emergencyRoom.callNextPatient();
        emergencyRoom.displayQueue();
    }
}