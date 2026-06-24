import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PlacementOperations obj =
                new PlacementOperations();

        int choice;

        do {

            System.out.println("\n===== PLACEMENT PREPARATION TRACKER =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Progress");
            System.out.println("4. View Progress Report");
            System.out.println("5. Update Progress");
            System.out.println("6. Weak Subjects");
            System.out.println("7. Strong Subjects");
            System.out.println("8. Delete Progress");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    obj.addStudent();
                    break;

                case 2:
                    obj.viewStudents();
                    break;

                case 3:
                    obj.addProgress();
                    break;

                case 4:
                    obj.viewProgressReport();
                    break;

                case 5:
                    obj.updateProgress();
                    break;

                case 6:
                    obj.weakSubjects();
                    break;

                case 7:
                    obj.strongSubjects();
                    break;

                case 8:
                    obj.deleteProgress();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 9);
    }
}