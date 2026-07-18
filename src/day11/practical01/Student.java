package day11.practical01;

public class Student {

   
    int rollNumber;
    String name;
    int marks;
    int attendance;

   
    public void assignData(int rollNumber, String name, int marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    
    public boolean calculateResult() {
        return marks >= 40;
    }

   
    public void displayProfile() {
        String status = calculateResult() ? "PASS" : "FAIL";
        System.out.println(rollNumber + " - " + name + " - Marks: " + marks
                + " - Attendance: " + attendance + "% - " + status);
    }
}