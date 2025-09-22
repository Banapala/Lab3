/**
 * This program takes three numbers inputted by the user
 * and organizes them from smallest to largest
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/21/2025
 */
import java.util.Scanner;
public class Sorting_Starter
{
    public static void main (String[] args){
        int num1, num2, num3, low, med, high;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Please enter first number: ");
        num1 = keyboard.nextInt();
        System.out.print("Please enter second number: ");
        num2 = keyboard.nextInt();
        System.out.print("Please enter third number: ");
        num3 = keyboard.nextInt();
        
        if (num1 < num2 && num1< num3){ 
            low = num1; 
            if (num2 < num3) {
                med = num2;
                high = num3;}
            else {
                med = num3;
                high = num2;
            }
        }
        
        else if (num2 < num3) { 
            low = num2;
            if (num1 < num3) {
                med = num1;
                high = num3; }
            else {
                med = num3;
                high = num1;
            }
            }
        else { 
           low = num3;
           if (num1 < num2) {
               med = num1;
               high = num2;
           }
           else {
               med = num2;
               high = num1;
           }
        }
        System.out.print("The numbers sorted from smallest \nto largest are: " + low + " " + med + " " + high + "\n");
    }////end main
}////end class
