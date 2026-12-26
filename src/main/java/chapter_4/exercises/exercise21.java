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
        String imei = sc.nextLine();

        //validate the format by checking the length and hyphen placement
        if((imei.length() == 18) && (imei.charAt(2) == '-' && imei.charAt(9) == '-' && imei.charAt(16) == '-')){
            System.out.println(imei + " is a valid number");
        } else {
            System.out.println(imei + " is an invalid number");
        }
    }    
}
