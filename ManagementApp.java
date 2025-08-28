import java.util.Scanner;

public class ManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        try {

            while (true) {

                System.out.println("\n======== Student Management System ========");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search by ID");
                System.out.println("4. Remove Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        try {
                            sc.nextLine();
                            System.out.print("Enter the Sutdent Name : ");
                            String name = sc.nextLine();

                            System.out.print("Enter the Sutdent Id : ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter the Sutdent Course : ");
                            String course = sc.nextLine();

                            System.out.print("Enter the Sutdent Year : ");
                            String year = sc.nextLine();

                            System.out.print("Enter the Sutdent College Name : ");
                            StringBuilder collegeName = new StringBuilder(sc.nextLine());

                            System.out.print("Enter the Sutdent Gmail : ");
                            StringBuilder Gmail = new StringBuilder(sc.nextLine());

                            System.out.print("Enter the Sutdent Phone Number : ");
                            String phoneNo = sc.nextLine();

                            Student s = new Student(name, id, course, year, collegeName, phoneNo, Gmail);

                            sm.addList(s);

                            System.out.println("----------------Student Details Added----------------");

                            break;
                        } catch (Exception e) {
                            System.out.println("Enter the correct detail ");
                            System.out.println("Try Again...!");
                        }

                    case 2:
                        try {
                            if (!sm.getStudentList().isEmpty()) {
                                sm.showStudentInfo();
                            } else {
                                System.out.println("student Details Not Found.....!");
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Some Thing Went Wrong !");
                        }

                    case 3:
                        try {
                            System.out.print("Enter the Student Id: ");
                            int searchId = sc.nextInt();
                            Student found = sm.getId(searchId);

                            if (found != null) {
                                System.out.println("=======Student Details=======");
                                System.out.println("Student Name: " + found.getStudentName());
                                System.out.println("Student Id: " + found.getstudentIdNo());
                                System.out.println("Course: " + found.getCourse());
                                System.out.println("Year: " + found.getSemYear());
                                System.out.println("College: " + found.getClgName());
                                System.out.println("Phone: " + found.getPhoneNo());
                                System.out.println("Gmail: " + found.getstudentGmail());
                                System.out.println("===============================");
                                System.out.println();
                            } else {
                                System.out.println(" Student not found.");
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Some Thing Went Wrong !");
                        }

                    case 4:
                        try {
                            System.out.println("Ennter the Student Id: ");
                            int stdId = sc.nextInt();

                            Student std = sm.removeStudent(stdId);

                            if (std != null) {
                                System.out.println("======== Student Details Removed ========");
                            } else {
                                System.out.println("Id Number Student Not Found .....!");
                            }
                            break;

                        } catch (Exception e) {
                            System.out.println("Some Thing Went Wrong !");
                        }

                    case 5:
                        System.out.println("Program Exiting !.....");
                        return;
                    default:
                        System.out.println("Invalid Choice");

                }

            }
        } catch (Exception e) {
            System.out.println("Try Again.....! ");
            System.out.println("Fill Correct Information .....");
        }

        sc.close();

    }

}
