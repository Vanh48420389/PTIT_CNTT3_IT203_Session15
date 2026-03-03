import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class TreatmentStep {
    private String description;
    private String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + description;
    }
}

class Patient {
    private String name;
    public Patient(String name) { this.name = name; }
    public String getName() { return name; }
}

class EmergencyCase {
    private Patient patient; // Đã khớp với tên lớp ở trên
    private Stack<TreatmentStep> steps;

    public EmergencyCase(Patient patient) {
        this.patient = patient;
        this.steps = new Stack<>();
    }

    public Patient getPatient() { return patient; }

    public void addStep(TreatmentStep step) {
        steps.push(step);
    }

    public TreatmentStep undoStep() {
        if (steps.isEmpty()) return null;
        return steps.pop();
    }

    public void displaySteps() {
        System.out.println("Lịch sử xử lý BN " + patient.getName() + ":");
        if (steps.isEmpty()) {
            System.out.println("- Trống");
        } else {
            for (int i = steps.size() - 1; i >= 0; i--) {
                System.out.println("  + " + steps.get(i));
            }
        }
    }
}

class EmergencyCaseQueue {
    private Queue<EmergencyCase> cases;

    public EmergencyCaseQueue() {
        this.cases = new LinkedList<>();
    }

    public void addCase(EmergencyCase c) {
        cases.add(c);
    }

    public EmergencyCase getNextCase() {
        return cases.poll();
    }
}

public class Bai5 {
    public static void main(String[] args) {
        EmergencyCaseQueue erQueue = new EmergencyCaseQueue();

        erQueue.addCase(new EmergencyCase(new Patient("Nguyễn Văn A")));
        erQueue.addCase(new EmergencyCase(new Patient("Trần Thị B")));

        EmergencyCase currentCase = erQueue.getNextCase();
        if (currentCase != null) {
            currentCase.addStep(new TreatmentStep("Tiếp nhận", "08:00"));
            currentCase.addStep(new TreatmentStep("Xét nghiệm máu", "08:15"));
            currentCase.addStep(new TreatmentStep("Nhập sai chỉ số", "08:20"));

            currentCase.undoStep();

            currentCase.addStep(new TreatmentStep("Chụp X-Quang", "08:25"));
            currentCase.displaySteps();
        }

        EmergencyCase nextCase = erQueue.getNextCase();
        if (nextCase != null) {
            System.out.println("\nBệnh nhân tiếp theo trong hàng đợi: " + nextCase.getPatient().getName());
        }
    }
}