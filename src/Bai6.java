import java.util.*;

class Patient {
    String id, name, gender;
    int age;

    public Patient(String id, String name, int age, String gender) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class PatientWaitingQueue {
    Queue<Patient> waitingQueue = new LinkedList<>();

    public void addPatient(Patient p) {
        waitingQueue.add(p);
    }

    public Patient nextPatient() {
        return waitingQueue.poll();
    }

    public int getTotalPatients() {
        return waitingQueue.size();
    }
}

// --- PHẦN 2: LỊCH SỬ CHỈNH SỬA BỆNH ÁN (Stack) ---
class EditAction {
    String description, editedBy, editTime;

    public EditAction(String description, String editedBy, String editTime) {
        this.description = description;
        this.editedBy = editedBy;
        this.editTime = editTime;
    }
}

class MedicalRecordHistory {
    Stack<EditAction> editStack = new Stack<>();
    String recordId;

    public MedicalRecordHistory(String recordId) {
        this.recordId = recordId;
    }

    public void addHistory(EditAction action) {
        editStack.push(action);
    }
}

class Ticket {
    int ticketNumber;
    String issuedTime;

    public Ticket(int ticketNumber, String issuedTime) {
        this.ticketNumber = ticketNumber;
        this.issuedTime = issuedTime;
    }
}

class TicketSystem {
    Queue<Ticket> ticketQueue = new LinkedList<>();
    int currentNumber = 0;

    public void issueTicket() {
        currentNumber++;
        ticketQueue.add(new Ticket(currentNumber, "Now"));
    }

    public Ticket callNumber() {
        return ticketQueue.poll();
    }
}
class InputAction {
    String fieldName, oldValue, newValue, actionTime;

    public InputAction(String fieldName, String oldValue, String newValue, String actionTime) {
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.actionTime = actionTime;
    }
}

class UndoManager {
    Stack<InputAction> undoStack = new Stack<>();
    int maxUndoSteps;

    public UndoManager(int maxUndoSteps) {
        this.maxUndoSteps = maxUndoSteps;
    }

    public void recordAction(InputAction action) {
        if (undoStack.size() >= maxUndoSteps) {
            undoStack.remove(0);
        }
        undoStack.push(action);
    }

    public InputAction undo() {
        return undoStack.isEmpty() ? null : undoStack.pop();
    }
}

public class Bai6 {
    public static void main(String[] args) {
        TicketSystem ts = new TicketSystem();
        ts.issueTicket();
        ts.issueTicket();
        System.out.println("Gọi số: " + ts.callNumber().ticketNumber);

        UndoManager undoer = new UndoManager(5);
        undoer.recordAction(new InputAction("Chẩn đoán", "Ho", "Viêm phổi", "10:00"));
        InputAction last = undoer.undo();
        if (last != null) System.out.println("Hoàn tác trường: " + last.fieldName);
    }
}