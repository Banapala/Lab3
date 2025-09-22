/**
 * ProgChall_1 asks the user to enter a number between one and three.
 * The program then takes this number and replaces it with an identical roman numeral
 * 
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/21/2025
 */
import java.util.Scanner;
public class ProbChall_1 { 
    public static void main (String[] args){
        int num;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter a number between 1 and 3: ");
        num = keyboard.nextInt();
        
        switch(num){
            case 1:
                System.out.println("Your number converted to Roman Numerals is I");
                break;
            case 2:
                System.out.println("Your number converted to Roman Numerals is II");
                break;
            case 3:
                System.out.println("Your number converted to Roman Numerals is III");
                break;
            default:
                System.out.println(num + " was not a valid number, as it must be \nbetween 1 and 3");
        }
    }
}
