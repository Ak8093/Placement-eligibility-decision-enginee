
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        Candidate candidate = new Candidate(
                name, percentage, backlogs, graduationYear);
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026);
        boolean percentagePass = candidate.getPercentage() >= job.getMinimumPercentage();
        boolean backlogPass = candidate.getBacklogs() <= job.getMaximumBacklogs();
        boolean yearPass = candidate.getGraduationYear() == job.getRequiredGraduationYear();
        boolean eligible = percentagePass && backlogPass && yearPass;

        System.out.println("===============================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("===============================================");

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        // System.out.println("Minimum Percentage: " + job.getMinimumPercentage());
        // System.out.println("Maximum Backlogs: " + job.getMaximumBacklogs());
        // System.out.println("Required Gradution Year: " +
        // job.getRequiredGraduationYear());
        System.out.println();

        if (percentagePass) {
            System.out.println("Percentage: PASS ");
        } else {
            System.out.println("Percentage: FAIL ");
        }
        if (backlogPass) {
            System.out.println("Backlog: PASS ");
        } else {
            System.out.println("Backlog: FAIL ");
        }
        if (yearPass) {
            System.out.println("Graduation Year: PASS");
        } else {
            System.out.println("Graduation Year: FAIL");
        }
        System.out.println();
        if (eligible) {
            System.out.println("Final Result: ELIGIBLE");
        } else {
            System.out.println("Final Result: NOT ELIGIBLE");
        }
        System.out.println("=============================================================");
        sc.close();
    }
}
