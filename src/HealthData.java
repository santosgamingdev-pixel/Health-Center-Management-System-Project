import java.util.Scanner;

public class HealthData {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        int currentYear = 2024;
        double taxRate = 0.05;

        // ---------------- STAFF 1 ----------------
        System.out.println("Enter Staff Member 1 Info:");
        System.out.print("First name: ");
        String staff1First = scnr.next();
        System.out.print("Last name: ");
        String staff1Last = scnr.next();
        System.out.print("Year of birth: ");
        int staff1Birth = scnr.nextInt();
        System.out.print("Gender: ");
        String staff1Gender = scnr.next();
        System.out.print("Department: ");
        String staff1Dept = scnr.next();
        System.out.print("Job title: ");
        String staff1Job = scnr.next();
        System.out.print("Weekly hours: ");
        double staff1Hours = scnr.nextDouble();
        System.out.print("Wage rate: ");
        double staff1Rate = scnr.nextDouble();

    }
}