
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int hallNo;
    int seatNo;

    Student(String name, int rollNo, int hallNo, int seatNo) {
        this.name = name;
        this.rollNo = rollNo;
        this.hallNo = hallNo;
        this.seatNo = seatNo;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Hall Number: " + hallNo);
        System.out.println("Seat Number: " + seatNo);
    }
}

class Hall {
    int hallNo;

    Hall(int hallNo) {
        this.hallNo = hallNo;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Hall> halls = new ArrayList<>();
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
           
            System.out.println("1. Hall Allotment Registration");
            System.out.println("2. Enter Student Details");
            System.out.println("3. View Student Details");
            System.out.println("4. View Seating Arrangements");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Hall Number: ");
                    int hallNo = sc.nextInt();

                    boolean exists = false;

                    for (Hall h : halls) {
                        if (h.hallNo == hallNo) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Hall already registered!");
                    } else {
                        halls.add(new Hall(hallNo));
                        System.out.println("Hall registered successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int rollNo = sc.nextInt();

                    System.out.print("Enter Hall Number: ");
                    hallNo = sc.nextInt();

                    exists = false;

                    for (Hall h : halls) {
                        if (h.hallNo == hallNo) {
                            exists = true;
                            break;
                        }
                    }

                    if (!exists) {
                        System.out.println("No such hall exists!");
                        System.out.println("Registered Hall Numbers:");

                        for (Hall h : halls) {
                            System.out.println(h.hallNo);
                        }
                    } else {

                        System.out.print("Enter Seat Number: ");
                        int seatNo = sc.nextInt();

                        boolean duplicate = false;

                        for (Student s : students) {
                            if (s.rollNo == rollNo ||
                                (s.hallNo == hallNo && s.seatNo == seatNo)) {
                                duplicate = true;
                                break;
                            }
                        }

                        if (duplicate) {
                            System.out.println("Roll number or seat already allocated!");
                        } else {
                            Student student = new Student(
                                name, rollNo, hallNo, seatNo
                            );

                            students.add(student);
                            System.out.println("Student details added successfully!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    int searchRoll = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.rollNo == searchRoll) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Hall Number: ");
                    hallNo = sc.nextInt();

                    exists = false;

                    for (Hall h : halls) {
                        if (h.hallNo == hallNo) {
                            exists = true;
                            break;
                        }
                    }

                    if (!exists) {
                        System.out.println("No such hall exists!");
                    } else {
                        System.out.println("\nHall Number: " + hallNo);
                        System.out.println("Seating Arrangement:");

                        boolean seatFound = false;

                        for (Student s : students) {
                            if (s.hallNo == hallNo) {
                                System.out.println(
                                    "Seat No: " + s.seatNo +
                                    " | Roll No: " + s.rollNo
                                );
                                seatFound = true;
                            }
                        }

                        if (!seatFound) {
                            System.out.println("No students allocated in this hall.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
