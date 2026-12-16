import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String name = s.next();
        double percentage = s.nextDouble();
        int backlogs = s.nextInt();
        int graduationYear = s.nextInt();

        System.out.println("Candidate : " + name);
        System.out.println("Percentage : " + percentage);
        System.out.println("Backlogs : " + backlogs);
        System.out.println("Graduation year : " + graduationYear);
    }
}
