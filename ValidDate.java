/**
 * This program takes any date inputted by the user and
 * states whether or not it is a real date, including why not if not
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 9/21/2025
 */
import java.util.Scanner;
public class ValidDate { 
    public static void main (String[] args){
        int month, day, year;
        String temp, output;
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");

        output = " ";
        System.out.print("Please enter a month, day, and year in \nmm/dd/yyyy format: ");
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1); 
        year = Integer.parseInt(temp);

        boolean isValid = false;
        
        if (day < 1) { 
            output = "Cannot have less than 1 day in any month.";   
        }
        else if (day > 31) {
            output = "Cannot have more than 31 days in any month.";
        }
        else{  
            switch(month){
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = true;
                break;
                case 4: case 6: case 9: case 11:
                    if (day <= 30) {
                    isValid = true;
                }
                        else {
                            output = "Cannot have 31 days in this month.";
                    }
                    break;
                case 2: 
                    boolean isLeapYear = false;
                        if(year%400==0 || (year%4==0&&!(year%100==0)))
                            isLeapYear = true;
                            if (isLeapYear){
                                if(day <=29) { 
                                  isValid = true;
                                }
                                else {
                                output = "Cannot have 30 or more days in this month.";
                            }
                        }
                            else{
                                if(day <= 28) 
                                  isValid = true;
                                else
                                    output = "Cannot have 29 or more days in a non-leap year.";
                            }
                    break;
                
                default:
                    output = "Months must be 1 to 12.";
            }
        }
        
        if (isValid) {
            System.out.print(month + "/" + day + "/" + year + " is a valid date. \n");
        }
        else {
            System.out.print(month + "/" + day + "/" + year + " is not a valid date. \n" + output + "\n");
        }
    }
}
