/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mylooplab;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Mylooplab {

    /**
     * @param args the command line arguments
     */
  
     public static void main(String[] args) {
        
      Scanner input = new Scanner(System.in);
      
      while (true) {
        
          System.out.println("Hello! Please select an activity (1-5).");
        System.out.println("1. Multiplication Table Generator");
        System.out.println("2. Sum of Natural Numbers");
        System.out.println("3. Factorial Calculator");
        System.out.println("4. Even and Odd Numbers");
        System.out.println("5. Reverse Digits of a Number");
        int option = input.nextInt();
        
            switch (option) {
                
                case 1:
                System.out.println("you have chosen: Activity 1 - Multiplication Table Generator ");
                System.out.println("Please input a number.");
                int number1number  = input.nextInt();
                
                 for (int a = 1; a <= 10;) {
                 int number1sum = number1number * a;
                 System.out.println(number1number + " x " + a + " = " + number1sum);
                 a = a + 1;
                }
            System.out.println();
            
            break;
            
              case 2:
            
            System.out.println("You have chosen: Activity 2 - Sum of Natural Numbers (while loop)");    
            System.out.println("Please input an integer.");
            int x = input.nextInt();
            int y = 1;
            int number2sum = 0;
            
                while(y <= x ) {
                    number2sum = number2sum + y;
                    y = y + 1;
                }
            
            System.out.println("The sum of all integers from 1 to " + x + " is: " + number2sum);
            System.out.println();
        
        break;
        
        case 3:
            
            System.out.println("You have chosen: Activity 3 - Factorial Calculator (do-while loop)");
            System.out.println("Please input an integer.");
            int number3value = input.nextInt();
            int c = 1;
            int number3factorial = 1;    
            
                do {
                    number3factorial = number3factorial * c;
                    c = c + 1;
                }
                while ( c <= number3value );
            
            System.out.println(number3value + " factorial is equal to: " + number3factorial);
            System.out.println();
        
        break;

        
        case 4:
           
            System.out.println("You have chosen: Activity 4 - Even and Odd Numbers (for loop)");
        System.out.println("Please input an integer.");
        int number4value = input.nextInt();
        
            System.out.print("The odd numbers from 1 to " + number4value + " is: ");
                for (int odd4 = 1; odd4 <= number4value;) {
                    System.out.print(odd4 + " ");
                    odd4 = odd4 + 2;
                } 
            System.out.println();
            
            System.out.print("The even numbers from 1 to " + number4value + " is: ");
                for (int even4 = 2; even4 <= number4value;) {
                    System.out.print(even4 + " ");
                    even4 = even4 + 2;
                } 
            System.out.println();
            System.out.println();
            
        break;
        
        case 5:
            
            System.out.println("You have chosen: Activity 5 - Reverse Digits of a Number (while loop)");
        System.out.println("Please input a number.");
        int number5value = input.nextInt();
        int reversedvalue = 0;
            
            while ( number5value !=0 ){
                
                int lastdigit = number5value % 10;
                reversedvalue = reversedvalue * 10 + lastdigit;
                
                number5value = number5value / 10;
                
            }
            
        System.out.println("The reversed value is: " + reversedvalue);   
        System.out.println();
        
        break;
        
        default:
            System.out.println("Please input numbers from 1-5.");
            System.out.println();
        
     }
      }
      
      
        
    }
}

            
                    
            
                    
                    
        
  
