import java.util.Scanner;

public class HealthData {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        int currentYear = 2024;
        double taxRate = 0.05;

        // ---------------- STAFF 1 ----------------
        System.out.println("Enter Staff Member 1 Info:");

        System.out.print("First name: ");
        String staff1First = scnr.nextLine();

        System.out.print("Last name: ");
        String staff1Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int staff1Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String staff1Gender = scnr.nextLine();

        System.out.print("Department: ");
        String staff1Dept = scnr.nextLine();

        System.out.print("Job title: ");
        String staff1Job = scnr.nextLine();

        System.out.print("Weekly hours: ");
        double staff1Hours = scnr.nextDouble();

        System.out.print("Wage rate: ");
        double staff1Rate = scnr.nextDouble();
        scnr.nextLine();


        // ---------------- STAFF 2 ----------------
        System.out.println("\nEnter Staff Member 2 Info:");

        System.out.print("First name: ");
        String staff2First = scnr.nextLine();

        System.out.print("Last name: ");
        String staff2Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int staff2Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String staff2Gender = scnr.nextLine();

        System.out.print("Department: ");
        String staff2Dept = scnr.nextLine();

        System.out.print("Job title: ");
        String staff2Job = scnr.nextLine();

        System.out.print("Weekly hours: ");
        double staff2Hours = scnr.nextDouble();

        System.out.print("Wage rate: ");
        double staff2Rate = scnr.nextDouble();
        scnr.nextLine();


        // ---------------- STAFF 3 ----------------
        System.out.println("\nEnter Staff Member 3 Info:");

        System.out.print("First name: ");
        String staff3First = scnr.nextLine();

        System.out.print("Last name: ");
        String staff3Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int staff3Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String staff3Gender = scnr.nextLine();

        System.out.print("Department: ");
        String staff3Dept = scnr.nextLine();

        System.out.print("Job title: ");
        String staff3Job = scnr.nextLine();

        System.out.print("Weekly hours: ");
        double staff3Hours = scnr.nextDouble();

        System.out.print("Wage rate: ");
        double staff3Rate = scnr.nextDouble();
        scnr.nextLine();


        // ---------------- PATIENT 1 ----------------
        System.out.println("\nEnter Patient 1 Info:");

        System.out.print("First name: ");
        String pat1First = scnr.nextLine();

        System.out.print("Last name: ");
        String pat1Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int pat1Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String pat1Gender = scnr.nextLine();

        System.out.print("Phone number: ");
        String pat1Phone = scnr.nextLine();

        System.out.println("Enter Patient 1 Vitals:");
        System.out.print("Weight (lb): ");
        double pat1Weight = scnr.nextDouble();

        System.out.print("Height (in): ");
        double pat1Height = scnr.nextDouble();

        System.out.print("Temperature (C): ");
        double pat1TempC = scnr.nextDouble();

        System.out.print("Pulse rate: ");
        double pat1Pulse = scnr.nextDouble();

        System.out.print("Respiratory rate: ");
        double pat1Resp = scnr.nextDouble();

        System.out.print("Blood pressure upper: ");
        int pat1BPup = scnr.nextInt();

        System.out.print("Blood pressure lower: ");
        int pat1BPlow = scnr.nextInt();

        System.out.print("Allergies (1 = Yes, 0 = No): ");
        int pat1Allergy = scnr.nextInt();
        scnr.nextLine();

        String pat1AllergyType = "None";
        if (pat1Allergy == 1) {
            System.out.print("Type of allergy: ");
            pat1AllergyType = scnr.nextLine();
        }


        // ---------------- PATIENT 2 ----------------
        System.out.println("\nEnter Patient 2 Info:");

        System.out.print("First name: ");
        String pat2First = scnr.nextLine();

        System.out.print("Last name: ");
        String pat2Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int pat2Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String pat2Gender = scnr.nextLine();

        System.out.print("Phone number: ");
        String pat2Phone = scnr.nextLine();

        System.out.println("Enter Patient 2 Vitals:");
        System.out.print("Weight (lb): ");
        double pat2Weight = scnr.nextDouble();

        System.out.print("Height (in): ");
        double pat2Height = scnr.nextDouble();

        System.out.print("Temperature (C): ");
        double pat2TempC = scnr.nextDouble();

        System.out.print("Pulse rate: ");
        double pat2Pulse = scnr.nextDouble();

        System.out.print("Respiratory rate: ");
        double pat2Resp = scnr.nextDouble();

        System.out.print("Blood pressure upper: ");
        int pat2BPup = scnr.nextInt();

        System.out.print("Blood pressure lower: ");
        int pat2BPlow = scnr.nextInt();

        System.out.print("Allergies (1 = Yes, 0 = No): ");
        int pat2Allergy = scnr.nextInt();
        scnr.nextLine();

        String pat2AllergyType = "None";
        if (pat2Allergy == 1) {
            System.out.print("Type of allergy: ");
            pat2AllergyType = scnr.nextLine();
        }


        // ---------------- PATIENT 3 ----------------
        System.out.println("\nEnter Patient 3 Info:");

        System.out.print("First name: ");
        String pat3First = scnr.nextLine();

        System.out.print("Last name: ");
        String pat3Last = scnr.nextLine();

        System.out.print("Year of birth: ");
        int pat3Birth = scnr.nextInt();
        scnr.nextLine();

        System.out.print("Gender: ");
        String pat3Gender = scnr.nextLine();

        System.out.print("Phone number: ");
        String pat3Phone = scnr.nextLine();

        System.out.println("Enter Patient 3 Vitals:");
        System.out.print("Weight (lb): ");
        double pat3Weight = scnr.nextDouble();

        System.out.print("Height (in): ");
        double pat3Height = scnr.nextDouble();

        System.out.print("Temperature (C): ");
        double pat3TempC = scnr.nextDouble();

        System.out.print("Pulse rate: ");
        double pat3Pulse = scnr.nextDouble();

        System.out.print("Respiratory rate: ");
        double pat3Resp = scnr.nextDouble();

        System.out.print("Blood pressure upper: ");
        int pat3BPup = scnr.nextInt();

        System.out.print("Blood pressure lower: ");
        int pat3BPlow = scnr.nextInt();

        System.out.print("Allergies (1 = Yes, 0 = No): ");
        int pat3Allergy = scnr.nextInt();
        scnr.nextLine();

        String pat3AllergyType = "None";
        if (pat3Allergy == 1) {
            System.out.print("Type of allergy: ");
            pat3AllergyType = scnr.nextLine();
        }


        // ---------------- RATINGS ----------------
        System.out.println("\nRatings from Patient 1:");
        double r11 = scnr.nextDouble();
        double r12 = scnr.nextDouble();
        double r13 = scnr.nextDouble();

        System.out.println("\nRatings from Patient 2:");
        double r21 = scnr.nextDouble();
        double r22 = scnr.nextDouble();
        double r23 = scnr.nextDouble();

        System.out.println("\nRatings from Patient 3:");
        double r31 = scnr.nextDouble();
        double r32 = scnr.nextDouble();
        double r33 = scnr.nextDouble();


        // ---------------- STAFF CALCULATIONS ----------------
        int age1 = currentYear - staff1Birth;
        double weekly1 = staff1Hours * staff1Rate;
        double annual1 = weekly1 * 52;
        double tax1 = annual1 * taxRate;
        double net1 = annual1 - tax1;
        double avgRate1 = (r11 + r21 + r31) / 3;

        int age2 = currentYear - staff2Birth;
        double weekly2 = staff2Hours * staff2Rate;
        double annual2 = weekly2 * 52;
        double tax2 = annual2 * taxRate;
        double net2 = annual2 - tax2;
        double avgRate2 = (r12 + r22 + r32) / 3;

        int age3 = currentYear - staff3Birth;
        double weekly3 = staff3Hours * staff3Rate;
        double annual3 = weekly3 * 52;
        double tax3 = annual3 * taxRate;
        double net3 = annual3 - tax3;
        double avgRate3 = (r13 + r23 + r33) / 3;

        double totalSalary = annual1 + annual2 + annual3;
        double budget100 = (totalSalary / 3) * 100;


        // ---------------- PATIENT CALCULATIONS ----------------
        int pat1Age = currentYear - pat1Birth;
        double pat1BMI = (pat1Weight * 703) / (pat1Height * pat1Height);
        double pat1TempF = pat1TempC * 9.0 / 5.0 + 32;

        int pat2Age = currentYear - pat2Birth;
        double pat2BMI = (pat2Weight * 703) / (pat2Height * pat2Height);
        double pat2TempF = pat2TempC * 9.0 / 5.0 + 32;

        int pat3Age = currentYear - pat3Birth;
        double pat3BMI = (pat3Weight * 703) / (pat3Height * pat3Height);
        double pat3TempF = pat3TempC * 9.0 / 5.0 + 32;

        double avgWeight = (pat1Weight + pat2Weight + pat3Weight) / 3;
        double avgHeight = (pat1Height + pat2Height + pat3Height) / 3;


        // ---------------- OUTPUT ----------------
        System.out.println("\n=== STAFF RESULTS ===");
        System.out.printf("%s %s - Age: %d, Annual: %.2f, Net: %.2f, Rating: %.2f\n",
                staff1First, staff1Last, age1, annual1, net1, avgRate1);

        System.out.printf("%s %s - Age: %d, Annual: %.2f, Net: %.2f, Rating: %.2f\n",
                staff2First, staff2Last, age2, annual2, net2, avgRate2);

        System.out.printf("%s %s - Age: %d, Annual: %.2f, Net: %.2f, Rating: %.2f\n",
                staff3First, staff3Last, age3, annual3, net3, avgRate3);


        System.out.println("\n=== PATIENT RESULTS ===");
        System.out.printf("%s %s - Age: %d, BMI: %.2f, TempF: %.2f\n",
                pat1First, pat1Last, pat1Age, pat1BMI, pat1TempF);

        System.out.printf("%s %s - Age: %d, BMI: %.2f, TempF: %.2f\n",
                pat2First, pat2Last, pat2Age, pat2BMI, pat2TempF);

        System.out.printf("%s %s - Age: %d, BMI: %.2f, TempF: %.2f\n",
                pat3First, pat3Last, pat3Age, pat3BMI, pat3TempF);


        System.out.println("\n=== STATISTICS ===");
        System.out.printf("Total Salary: %.2f\n", totalSalary);
        System.out.printf("Budget for 100 Staff: %.2f\n", budget100);
        System.out.printf("Average Weight: %.2f\n", avgWeight);
        System.out.printf("Average Height: %.2f\n", avgHeight);

        scnr.close();
    }
}