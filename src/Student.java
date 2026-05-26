import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class StudentNotFoundException extends Exception{
    StudentNotFoundException(String msg){
        super(msg);
    }
}
class DuplicateRollNoException extends Exception{
    DuplicateRollNoException(String message){
        super(message);
    }
}

class Student {
    String studentName;
    int rollNo;
    ArrayList<Grade> grades;

    Student(String studentName, int rollNo) {
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.grades = new ArrayList<Grade>();
    }

    void addGrade(Grade g) {
        grades.add(g);
    }

    void displayGrades() {
        for (Grade g : grades) {
            System.out.println("Subject: " + g.subjectName + "  Grade: " + g.grade);
        }
    }

    double calculateAverage() {
        HashMap<Character, Integer> gradePoints = new HashMap<>();
        gradePoints.put('A', 4);
        gradePoints.put('B', 3);
        gradePoints.put('C', 2);
        gradePoints.put('D', 1);
        gradePoints.put('F', 0);

        int total = 0;
        for (Grade g : grades) {
            total += gradePoints.get(g.grade);
        }
        return total / (double) grades.size();
    }
}
    class Grade {
        String subjectName;
        char grade;

        Grade(String subjectName, char grade) {
            this.subjectName = subjectName;
            this.grade = grade;
        }
    }

    class GradeManager{
        ArrayList<Student> students;

    GradeManager(){
        this.students = new ArrayList<>();
    }
    void addStudent (Student s) throws DuplicateRollNoException{
        for (Student student : students){
            if (student.rollNo == s.rollNo){
                throw new DuplicateRollNoException("Invalid Information");
            }
        }
        students.add(s);
    }
    void removeStudent (int rollNo) throws StudentNotFoundException{
        boolean found = false;
        for (Student s : students){
            if (s.rollNo == rollNo){
                students.remove(s);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new StudentNotFoundException("Invalid Information");
        }
    }
    Student searchStudent (int rollNo) throws StudentNotFoundException{
        for (Student s : students){
            if (s.rollNo == rollNo){
                return s;
            }
        }
        throw new StudentNotFoundException("Invalid Information");
    }
    void displayAllStudents(){
        for (Student s : students){
            System.out.println("Name: " + s.studentName);
            System.out.println("Roll No: " + s.rollNo);
            s.displayGrades();
            System.out.println("Average GPA: " + s.calculateAverage());
        }
    }
}

class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        int choice;
        do {
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Add Grade to Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1:
                    System.out.print("Enter the student name: ");
                    String name = scan.nextLine();
                    System.out.print("Enter the roll no: ");
                    int num = scan.nextInt();
                    scan.nextLine();
                    Student stu = new Student(name, num);
                    try {
                        manager.addStudent(stu);
                        System.out.println("Student added Successfully");
                    }
                    catch (DuplicateRollNoException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter the roll no: ");
                    int removeRollNo = scan.nextInt();
                    try {
                        manager.removeStudent(removeRollNo);
                        System.out.println("Student removed Successfully");
                    }
                    catch (StudentNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Enter the roll no: ");
                    int wantRollNo = scan.nextInt();
                    try {
                        Student found = manager.searchStudent(wantRollNo);
                        System.out.println("Name: " + found.studentName);
                        System.out.println("Roll No: " + found.rollNo);
                        found.displayGrades();
                    }
                    catch (StudentNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    manager.displayAllStudents();
                    break;
                case 5:
                    System.out.println("Enter the roll no: ");
                    int rollNo = scan.nextInt();
                    scan.nextLine();
                    System.out.println("Name of the Subject: ");
                    String subName = scan.nextLine();
                    System.out.println("Enter the grade: ");
                    char gr = scan.nextLine().toUpperCase().charAt(0);
                    if (gr != 'A' && gr != 'B' && gr != 'C' && gr != 'D' && gr != 'F') {
                        System.out.println("Invalid grade! Enter A, B, C, D or F only.");
                        break;
                    }
                    try {
                        Student found = manager.searchStudent(rollNo);
                        Grade grade = new Grade(subName, gr);
                        found.addGrade(grade);
                        System.out.println("Grade added Successfully");
                    }
                    catch (StudentNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Good Bye!");
                    break;
            }
        }while (choice != 6);
    }
}
