package hospital;

import java.util.*;

public class MediFlowDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> patientRecords = new HashMap<>();
        Queue<String> waitingQueue = new LinkedList<>();
        Stack<String> undoStack = new Stack<>();
        PriorityQueue<Integer> emergencyQueue = new PriorityQueue<>(Collections.reverseOrder());

        String opdSlots[] = new String[5];

        while (true) {

            System.out.println("\n===== MediFlow System =====");
            System.out.println("1 Register Patient");
            System.out.println("2 Book OPD Slot");
            System.out.println("3 Show Waiting Patients");
            System.out.println("4 Emergency Patient");
            System.out.println("5 Undo Appointment");
            System.out.println("6 Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    patientRecords.put(id, name);

                    System.out.println("Patient Registered Successfully");
                    break;

                case 2:

                    System.out.print("Enter Patient Name: ");
                    String patient = sc.nextLine();

                    waitingQueue.add(patient);
                    undoStack.push(patient);

                    boolean slotBooked = false;

                    for (int i = 0; i < opdSlots.length; i++) {

                        if (opdSlots[i] == null) {

                            opdSlots[i] = patient;
                            slotBooked = true;
                            break;

                        }

                    }

                    if (slotBooked)
                        System.out.println("OPD Appointment Booked");
                    else
                        System.out.println("No OPD Slots Available");

                    break;

                case 3:

                    System.out.println("Waiting Patients:");
                    System.out.println(waitingQueue);

                    System.out.println("Current OPD Slots:");

                    for (int i = 0; i < opdSlots.length; i++) {

                        System.out.println("Slot " + (i + 1) + " : " + opdSlots[i]);

                    }

                    break;

                case 4:

                    System.out.print("Enter Emergency Level (1-10): ");
                    int level = sc.nextInt();

                    emergencyQueue.add(level);

                    System.out.println("Emergency Patient Added");
                    break;

                case 5:

                    if (!undoStack.isEmpty()) {

                        String removed = undoStack.pop();
                        waitingQueue.remove(removed);

                        for (int i = 0; i < opdSlots.length; i++) {

                            if (opdSlots[i] != null && opdSlots[i].equals(removed)) {

                                opdSlots[i] = null;
                                break;

                            }

                        }

                        System.out.println("Undo Appointment for " + removed);

                    } else {

                        System.out.println("Nothing to Undo");

                    }

                    break;

                case 6:

                    System.out.println("System Closed");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid Choice");

            }
        }
    }
}