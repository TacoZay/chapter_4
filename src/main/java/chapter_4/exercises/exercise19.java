package chapter_4.exercises;
/*4.19 (Business: check ISBN-10) Rewrite Programming Exercise 3.9 by entering the ISBN
as a string  */

import java.util.Scanner;

public class exercise19 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Prompt the user to enter the 9 digits for the ISBN
        System.out.print("Enter the fisrt 9 digits of an ISBN as a string: ");
        String ISBN = sc.nextLine();

        //Split the ISBN number up into separate strings
        String d1String = ISBN.charAt(0)+"";
        String d2String = ISBN.charAt(1)+"";
        String d3String = ISBN.charAt(2)+"";
        String d4String = ISBN.charAt(3)+"";
        String d5String = ISBN.charAt(4)+"";
        String d6String = ISBN.charAt(5)+"";
        String d7String = ISBN.charAt(6)+"";
        String d8String = ISBN.charAt(7)+"";
        String d9String = ISBN.charAt(8)+"";

        //Convert the string variants into integers
        int d1 = Integer.parseInt(d1String);
        int d2 = Integer.parseInt(d2String);
        int d3 = Integer.parseInt(d3String);
        int d4 = Integer.parseInt(d4String);
        int d5 = Integer.parseInt(d5String);
        int d6 = Integer.parseInt(d6String);
        int d7 = Integer.parseInt(d7String);
        int d8 = Integer.parseInt(d8String);
        int d9 = Integer.parseInt(d9String);

        //Compute the checksum
        int checksum = (d1*1 + d2*2 + d3*3 + d4*4 + d5*5 + d6*6 + d7*7 + d8*8 + d9*9) % 11;

        //Determine the checksum & display the results
        if(checksum == 10){
            String d10 = "X";
            System.out.println("The ISBN-10 number is " + d1+d2+d3+d4+d5+d6+d7+d8+d9+d10);
        } else{
            int d10 = checksum;
            System.out.println("The ISBN-10 number is " + d1+d2+d3+d4+d5+d6+d7+d8+d9+d10);
        }
    }
}
