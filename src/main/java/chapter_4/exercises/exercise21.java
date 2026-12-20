package chapter_4.exercises;
/*4.21 (Check IMEI number) Write a program that prompts the
user to enter the International Mobile Equipment Identity
(IMEI) number in the format DD-DDDDDD-DDDDDD-D, where
D is a digit. Your program should check whether the input
is valid */

import java.util.Scanner;

public class exercise21 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Prompt the user to enter in an IMEI number
        System.out.print("Enter an IMEI number: ");
        String IMEI = sc.nextLine();

        //Check to see where the dashes are in IMEI
        if(!(IMEI.charAt(2) == '-') || !(IMEI.charAt(9) == '-') || !(IMEI.charAt(16) == '-')){
            System.out.println(IMEI + " is a not valid number");
        } else {
            System.out.println(IMEI + " is a valid number");
        }
    }    
}
