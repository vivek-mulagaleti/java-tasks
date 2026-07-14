import java.util.Scanner;

class Student {
    private String name;
    private int rollno;
    private int age;
    private String dept;

    public void setData(String name, int rollno, int age, String dept) {
        this.name = name;
        this.rollno = rollno;
        this.age = age;
        this.dept = dept;
    }

    public void getData() {
        System.out.println("Name Of The Student:" + name);
        System.out.println("Roll No:" + rollno);
        System.out.println("Age:" + age);
        System.out.println("Department:" + dept);
    }

    public int getRoll() {
        return rollno;
    }

    public void updateData(String name, int age, int rollno, String dept) {
        this.name = name;
        this.age = age;
        this.rollno = rollno;
        this.dept = dept;
        System.out.println("Data Updated");
    }
}

public class StudentManage {
    public static void main(String args[]) {
        Student std[] = new Student[10];
        int counter = 0;
        int choice;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("====Student Management====");
            System.out.println("1: Add Student \n 2:Display Student \n 3:Search Student \n 4:update Student \n 5:Exit");
            System.out.println("enter your choice");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Enter Student Name:");
                    String name;
                    int rollno, age;
                    String dept;
                    name = sc.nextLine();
                    System.out.println("Enter Student age:");
                    age = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter Student rollno:");
                    rollno = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter deptment name:");
                    dept = sc.nextLine();
                    std[counter] = new Student();
                    std[counter].setData(name, rollno, age, dept);
                    counter++;
                    break;
                case 2:
                    System.out.println("===Students Data===");
                    for (int i = 0; i <counter; i++) {
                        std[i].getData();
                    }
                    break;
                case 3:
                    System.out.println("Enter the student rollno:");
                    rollno = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i <counter; i++) {
                        if (std[i].getRoll() == rollno) {
                            std[i].getData();
                            break;
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter the Student rollno you want to upadate:");
                    rollno = Integer.parseInt(sc.nextLine());
                    name = sc.nextLine();
                    System.out.println("Enter Student age:");
                    age = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter Student rollno:");
                    rollno = Integer.parseInt(sc.nextLine());
                    System.out.println("Enter deptment name:");
                    dept = sc.nextLine();
                    for (int i = 0; i <counter; i++) {
                        if (std[i].getRoll() == rollno) {
                            std[i].updateData(name, age, rollno, dept);
                            break;
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exiting....");
                    break;
                default:
                    System.out.println("Enter a valid number");
                    break;
            }
        } while (choice != 5);
        sc.close();
    }
}
