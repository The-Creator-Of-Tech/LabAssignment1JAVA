import java.util.Scanner;


class Person{
    public String name;
    public int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public Person() {}

}


class Student extends Person{
    int rollNo;
    String course;
    int marks;
    String grade;

    public Student() {}

    public Student(String name, int age, int rollNo, String course, int marks, String grade){
        super(name,age);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = grade;
        calculateGrade();
    }

    public void inputDetails(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Roll NO: ");
        rollNo = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name: ");
        name = sc.nextLine();
        System.out.println("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Course: ");
        course = sc.nextLine();
        System.out.print("Enter Marks: ");
        marks = sc.nextInt();
        calculateGrade();
    }

    public void calculateGrade(){
        if(marks >= 90) grade = "A";
        else if(marks >= 75) grade = "B";
        else if(marks >= 60) grade = "C";
        else grade = "D";
    }

    public void displayDetails(){
        System.out.println("Name   : "+name);
        System.out.println("Age    : "+age);
        System.out.println("rollNo : "+rollNo);
        System.out.println("course : "+course);
        System.out.println("Marks  : "+marks);
        System.out.println("Grades : "+grade);

    }
}

public class Main 
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[50];
        int count = 0;
        int choice;
        do{
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    students[count] = new Student();
                    students[count].inputDetails();
                    count++;
                    break;
                case 2:
                    for(int i=0; i<count; i++){
                        students[i].displayDetails();
                        System.out.println("-----------------------");
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while(choice != 3);
    }
}

