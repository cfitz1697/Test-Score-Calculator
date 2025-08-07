import java.util.Scanner;

public class TSTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter test score 1: ");
        double score1 = scanner.nextDouble();
        
        System.out.print("Enter test score 2: ");
        double score2 = scanner.nextDouble();
        
        System.out.print("Enter test score 3: ");
        double score3 = scanner.nextDouble();
        
        TestScores scores = new TestScores(score1, score2, score3);
        
        System.out.println("Avg score: " + scores.getAverage());
        System.out.println("-----------------");
        System.out.println("Min score: " + scores.getMinimum());
        System.out.println("-----------------");
        System.out.println("Max score: " + scores.getMaximum());
        
        scanner.close();
    }
}