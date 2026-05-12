import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Comparator;

// ==============================
// PatientRecord Class
// ==============================
class PatientRecord {

    int recordID;
    int age;
    String gender;
    String medicalCondition;
    String hospital;
    String admissionType;
    double billingAmount;

    public PatientRecord(int recordID,
                         int age,
                         String gender,
                         String medicalCondition,
                         String hospital,
                         String admissionType,
                         double billingAmount) {

        this.recordID = recordID;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.hospital = hospital;
        this.admissionType = admissionType;
        this.billingAmount = billingAmount;
    }

    @Override
    public String toString() {

        return "ID: " + recordID +
                ", Age: " + age +
                ", Gender: " + gender +
                ", Condition: " + medicalCondition +
                ", Hospital: " + hospital +
                ", Admission: " + admissionType +
                ", Billing: $" + billingAmount;
    }
}

// ==============================
// Dynamic Array Implementation
// ==============================
class DynamicArray {

    private PatientRecord[] array;
    private int size;

    public DynamicArray() {
        array = new PatientRecord[10];
        size = 0;
    }

    // O(1) Average
    public void insertRecord(PatientRecord patient) {

        if (size == array.length) {
            resize();
        }

        array[size++] = patient;
    }

    // O(n)
    private void resize() {

        PatientRecord[] newArray =
                new PatientRecord[array.length * 2];

        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }

        array = newArray;
    }

    // O(n)
    public PatientRecord searchRecord(int id) {

        for (int i = 0; i < size; i++) {

            if (array[i].recordID == id) {
                return array[i];
            }
        }

        return null;
    }

    // O(n)
    public void deleteRecord(int id) {

        for (int i = 0; i < size; i++) {

            if (array[i].recordID == id) {

                for (int j = i; j < size - 1; j++) {
                    array[j] = array[j + 1];
                }

                array[size - 1] = null;
                size--;

                System.out.println("Record Deleted");
                return;
            }
        }

        System.out.println("Record Not Found");
    }

    // O(n)
    public void updateBilling(int id, double newAmount) {

        PatientRecord patient = searchRecord(id);

        if (patient != null) {

            patient.billingAmount = newAmount;
            System.out.println("Billing Updated");

        } else {

            System.out.println("Record Not Found");
        }
    }

    // O(n)
    public void traverseRecords() {

        if (size == 0) {
            System.out.println("No Records Available");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(array[i]);
        }
    }
}

// ==============================
// Linked List Implementation
// ==============================
class LinkedList {

    class Node {

        PatientRecord data;
        Node next;

        Node(PatientRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // O(n)
    public void insertRecord(PatientRecord patient) {

        Node newNode = new Node(patient);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // O(n)
    public PatientRecord searchRecord(int id) {

        Node current = head;

        while (current != null) {

            if (current.data.recordID == id) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // O(n)
    public void deleteRecord(int id) {

        if (head == null) {
            System.out.println("No Records Available");
            return;
        }

        if (head.data.recordID == id) {

            head = head.next;
            System.out.println("Record Deleted");
            return;
        }

        Node current = head;

        while (current.next != null &&
                current.next.data.recordID != id) {

            current = current.next;
        }

        if (current.next != null) {

            current.next = current.next.next;
            System.out.println("Record Deleted");

        } else {

            System.out.println("Record Not Found");
        }
    }

    // O(n)
    public void updateBilling(int id, double newAmount) {

        PatientRecord patient = searchRecord(id);

        if (patient != null) {

            patient.billingAmount = newAmount;
            System.out.println("Billing Updated");

        } else {

            System.out.println("Record Not Found");
        }
    }

    // O(n)
    public void traverseRecords() {

        if (head == null) {
            System.out.println("No Records Available");
            return;
        }

        Node current = head;

        while (current != null) {

            System.out.println(current.data);
            current = current.next;
        }
    }
}

// ==============================
// Hash Map Structure
// ==============================
class PatientHashMap {

    private HashMap<Integer, PatientRecord> map;

    public PatientHashMap() {
        map = new HashMap<>();
    }

    // O(1) Average
    public void insertRecord(PatientRecord patient) {

        map.put(patient.recordID, patient);
    }

    // O(1) Average
    public PatientRecord searchRecord(int id) {

        return map.get(id);
    }

    // O(1) Average
    public void deleteRecord(int id) {

        if (map.remove(id) != null) {

            System.out.println("Record Deleted");

        } else {

            System.out.println("Record Not Found");
        }
    }

    // O(1) Average
    public void updateBilling(int id, double newAmount) {

        PatientRecord patient = map.get(id);

        if (patient != null) {

            patient.billingAmount = newAmount;
            System.out.println("Billing Updated");

        } else {

            System.out.println("Record Not Found");
        }
    }

    // O(n)
    public void traverseRecords() {

        if (map.isEmpty()) {
            System.out.println("No Records Available");
            return;
        }

        for (PatientRecord patient : map.values()) {
            System.out.println(patient);
        }
    }
}

// ==============================
// Priority Queue Implementation
// ==============================
class EmergencyPriorityQueue {

    private PriorityQueue<PatientRecord> queue;

    public EmergencyPriorityQueue() {

        queue = new PriorityQueue<>(new Comparator<PatientRecord>() {

            @Override
            public int compare(PatientRecord p1,
                               PatientRecord p2) {

                if (p1.admissionType.equalsIgnoreCase("Emergency")
                        && p2.admissionType.equalsIgnoreCase("Routine")) {

                    return -1;
                }

                if (p1.admissionType.equalsIgnoreCase("Routine")
                        && p2.admissionType.equalsIgnoreCase("Emergency")) {

                    return 1;
                }

                // Higher billing amount gets higher priority
                return Double.compare(
                        p2.billingAmount,
                        p1.billingAmount
                );
            }
        });
    }

    // O(log n)
    public void insertRecord(PatientRecord patient) {

        queue.add(patient);
    }

    // O(log n)
    public void processNextPatient() {

        if (queue.isEmpty()) {

            System.out.println("No Patients in Queue");
            return;
        }

        PatientRecord patient = queue.poll();

        System.out.println("Processing Patient:");
        System.out.println(patient);
    }

    // O(1)
    public void displayQueueSize() {

        System.out.println(
                "Patients Waiting: " + queue.size()
        );
    }

    // O(n)
    public void traverseRecords() {

        if (queue.isEmpty()) {

            System.out.println("No Patients in Queue");
            return;
        }

        for (PatientRecord patient : queue) {
            System.out.println(patient);
        }
    }
}

// ==============================
// Benchmark Testing Class
// ==============================
class Benchmark {

    public static void runTests() {

        System.out.println(
                "\n===== PERFORMANCE TESTING ====="
        );

        int size = 10000;

        DynamicArray dynamicArray = new DynamicArray();
        LinkedList linkedList = new LinkedList();
        PatientHashMap hashMap = new PatientHashMap();

        long start;
        long end;

        // ------------------------------
        // Dynamic Array Insert Test
        // ------------------------------
        start = System.nanoTime();

        for (int i = 0; i < size; i++) {

            dynamicArray.insertRecord(
                    new PatientRecord(
                            i,
                            25,
                            "Male",
                            "Flu",
                            "Bowie Hospital",
                            "Routine",
                            500.0
                    )
            );
        }

        end = System.nanoTime();

        System.out.println(
                "Dynamic Array Insert Time: "
                        + (end - start) + " ns"
        );

        // ------------------------------
        // Linked List Insert Test
        // ------------------------------
        start = System.nanoTime();

        for (int i = 0; i < size; i++) {

            linkedList.insertRecord(
                    new PatientRecord(
                            i,
                            25,
                            "Female",
                            "Cold",
                            "Bowie Hospital",
                            "Routine",
                            400.0
                    )
            );
        }

        end = System.nanoTime();

        System.out.println(
                "Linked List Insert Time: "
                        + (end - start) + " ns"
        );

        // ------------------------------
        // Hash Map Insert Test
        // ------------------------------
        start = System.nanoTime();

        for (int i = 0; i < size; i++) {

            hashMap.insertRecord(
                    new PatientRecord(
                            i,
                            30,
                            "Male",
                            "Injury",
                            "Bowie Hospital",
                            "Emergency",
                            1000.0
                    )
            );
        }

        end = System.nanoTime();

        System.out.println(
                "Hash Map Insert Time: "
                        + (end - start) + " ns"
        );

        // ------------------------------
        // Search Tests
        // ------------------------------
        start = System.nanoTime();

        dynamicArray.searchRecord(9999);

        end = System.nanoTime();

        System.out.println(
                "Dynamic Array Search Time: "
                        + (end - start) + " ns"
        );

        start = System.nanoTime();

        linkedList.searchRecord(9999);

        end = System.nanoTime();

        System.out.println(
                "Linked List Search Time: "
                        + (end - start) + " ns"
        );

        start = System.nanoTime();

        hashMap.searchRecord(9999);

        end = System.nanoTime();

        System.out.println(
                "Hash Map Search Time: "
                        + (end - start) + " ns"
        );

        // ------------------------------
        // Delete Tests
        // ------------------------------
        start = System.nanoTime();

        dynamicArray.deleteRecord(5000);

        end = System.nanoTime();

        System.out.println(
                "Dynamic Array Delete Time: "
                        + (end - start) + " ns"
        );

        start = System.nanoTime();

        linkedList.deleteRecord(5000);

        end = System.nanoTime();

        System.out.println(
                "Linked List Delete Time: "
                        + (end - start) + " ns"
        );

        start = System.nanoTime();

        hashMap.deleteRecord(5000);

        end = System.nanoTime();

        System.out.println(
                "Hash Map Delete Time: "
                        + (end - start) + " ns"
        );
    }
}

// ==============================
// Main Driver Class
// ==============================
public class Main {

    public static void main(String[] args) {

        // Create Sample Patients
        PatientRecord p1 = new PatientRecord(
                1,
                45,
                "Male",
                "Heart Attack",
                "Bowie Hospital",
                "Emergency",
                15000.00
        );

        PatientRecord p2 = new PatientRecord(
                2,
                30,
                "Female",
                "Flu",
                "Bowie Hospital",
                "Routine",
                300.00
        );

        PatientRecord p3 = new PatientRecord(
                3,
                60,
                "Male",
                "Stroke",
                "Bowie Hospital",
                "Emergency",
                20000.00
        );

        // =========================
        // Dynamic Array Demo
        // =========================
        System.out.println(
                "\n===== DYNAMIC ARRAY ====="
        );

        DynamicArray array = new DynamicArray();

        array.insertRecord(p1);
        array.insertRecord(p2);

        array.traverseRecords();

        System.out.println("\nSearch Result:");
        System.out.println(array.searchRecord(1));

        array.updateBilling(1, 18000.00);

        System.out.println("\nAfter Billing Update:");
        array.traverseRecords();

        array.deleteRecord(2);

        // =========================
        // Linked List Demo
        // =========================
        System.out.println(
                "\n===== LINKED LIST ====="
        );

        LinkedList list = new LinkedList();

        list.insertRecord(p1);
        list.insertRecord(p2);

        list.traverseRecords();

        // =========================
        // Hash Map Demo
        // =========================
        System.out.println(
                "\n===== HASH MAP ====="
        );

        PatientHashMap map = new PatientHashMap();

        map.insertRecord(p1);
        map.insertRecord(p2);

        map.traverseRecords();

        // =========================
        // Priority Queue Demo
        // =========================
        System.out.println(
                "\n===== PRIORITY QUEUE ====="
        );

        EmergencyPriorityQueue queue =
                new EmergencyPriorityQueue();

        queue.insertRecord(p2);
        queue.insertRecord(p1);
        queue.insertRecord(p3);

        queue.displayQueueSize();

        queue.processNextPatient();
        queue.processNextPatient();
        queue.processNextPatient();

        // =========================
        // Benchmark Testing
        // =========================
        Benchmark.runTests();
    }
}
