/**
 * ProbChall_4 asks the user to input three different exame scores
 * the program then takes these scores, averages them, and 
 * tells you your overall grade
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/21/2025
 */
import java.util.Scanner;
public class ProgChall4
{
    public static void main (String[] args){
        int exam1, exam2, exam3;
        double examAvg;
        char grade;    

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter Exam 1 score: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter Exam 2 score: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter Exam 3 score: ");
        exam3 = keyboard.nextInt();
        examAvg = (double)(exam1+exam2+exam3)/3;
        if (examAvg >= 90 && examAvg <= 100)
            grade = 'A';
        else if (examAvg >= 80 && examAvg < 90)
            grade = 'B';
        else if (examAvg >= 70 && examAvg < 80)
            grade = 'C';
        else if (examAvg >= 60 && examAvg < 70)
            grade = 'D';
        else
        grade = 'F';
        System.out.printf("With an average score of %.1f\n Your grade is: %c\n", examAvg, grade);
            
    }////end main
}////end class
