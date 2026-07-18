package day07.practical01;

import java.util.Scanner;

public class WeeklyAttendanceRecorder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        int[] attendance = new int[7];

       
        for (int day = 0; day < 7; day++) {
            int value;
            while (true) {
                System.out.print("Enter attendance for Day " + (day + 1) + " (1 = Present, 0 = Absent): ");
                value = sc.nextInt();
                if (value == 0 || value == 1) {
                    break;
                }
                System.out.println("Invalid input: please enter only 0 or 1.");
            }
            attendance[day] = value;
        }

        
        int presentDays = 0;
        for (int day = 0; day < 7; day++) {
            if (attendance[day] == 1) {
                presentDays++;
            }
        }

        
        int absentDays = 7 - presentDays;
        double attendancePercentage = (presentDays / 7.0) * 100;

        
        System.out.println();
        System.out.println("WEEKLY ATTENDANCE");
        for (int day = 0; day < 7; day++) {
            System.out.println("Day " + (day + 1) + ": " + (attendance[day] == 1 ? "Present" : "Absent"));
        }
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%%n", attendancePercentage);

        
    }
}
