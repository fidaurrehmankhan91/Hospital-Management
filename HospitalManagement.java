import java.util.*;

public class HospitalManagement {

    // One patient record
    static class Patient {
        int id;
        String name;
        int age;
        String disease;
        int priority; // 1 = critical, 2 = serious, 3 = normal

        Patient(int id, String name, int age, String disease, int priority) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.disease = disease;
            this.priority = priority;
        }

        public String toString() {
            return "ID: " + id + " | " + name + " | Age: " + age
                    + " | " + disease + " | Priority: " + priority;
        }
    }

    // HashMap: finds any patient quickly by ID (keeps every record)
    static Map<Integer, Patient> records = new HashMap<>();

    // PriorityQueue: critical patients first; same priority = lower ID first
    static PriorityQueue<Patient> waiting = new PriorityQueue<>(
            (a, b) -> a.priority != b.priority ? a.priority - b.priority : a.id - b.id);

    // Stack: history of treated patients, latest on top
    static Stack<Patient> treated = new Stack<>();

    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    // Keeps asking until a whole number within the range is typed
    static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // not a number, so ask again
            }
            System.out.println("Enter a number from " + min + " to " + max);
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static void addPatient() {
        String name = readText("Name: ");
        int age = readInt("Age: ", 0, 120);
        String disease = readText("Disease: ");
        int priority = readInt("Priority (1=Critical, 2=Serious, 3=Normal): ", 1, 3);

        Patient p = new Patient(nextId++, name, age, disease, priority);
        records.put(p.id, p); // save the record
        waiting.add(p);       // join the waiting line
        System.out.println("Added. Patient ID is " + p.id);
    }

    static void treatNext() {
        Patient p = waiting.poll(); // removes the most urgent patient
        if (p == null) {
            System.out.println("No patients waiting.");
            return;
        }
        treated.push(p);
        System.out.println("Treating -> " + p);
    }

    static void searchPatient() {
        Patient p = records.get(readInt("Patient ID: ", 1, Integer.MAX_VALUE));
        System.out.println(p == null ? "Not found." : p.toString());
    }

    static void showWaiting() {
        if (waiting.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }
        // Copy the queue so the real one is not emptied
        PriorityQueue<Patient> copy = new PriorityQueue<>(waiting);
        while (!copy.isEmpty()) System.out.println(copy.poll());
    }

    static void showHistory() {
        if (treated.isEmpty()) {
            System.out.println("No patients treated yet.");
            return;
        }
        // Read from the top of the stack to the bottom
        for (int i = treated.size() - 1; i >= 0; i--) {
            System.out.println(treated.get(i));
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add patient");
            System.out.println("2. Treat next patient");
            System.out.println("3. Search patient");
            System.out.println("4. Show waiting list");
            System.out.println("5. Show treated history");
            System.out.println("6. Exit");

            switch (readInt("Choice: ", 1, 6)) {
                case 1: addPatient(); break;
                case 2: treatNext(); break;
                case 3: searchPatient(); break;
                case 4: showWaiting(); break;
                case 5: showHistory(); break;
                default: System.out.println("Goodbye!"); return;
            }
        }
    }
}
