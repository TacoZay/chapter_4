package chapter_4.exercises;
/*4.18(Student status and major) Write a program that prompts the user to enter two 
characters & displays the major and status represented in the characters. The 1st character 
indicates the major and the second is number 1, 2, 3, 4, which indicates whether a student 
is a freshman, sophomore, junior, or senior. Suppose the the following characters are used 
to denote the majors:
I: Information Management
C: Computer Science
A: Accounting */

import java.util.Scanner;

public class exercise18 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Prompt the user to enter 2 characters
        System.out.print("Enter two characters: ");
        String course = sc.nextLine();

        //Split the given class variable & make the corresponding majorString and statusString
        char major = course.charAt(0); char status = course.charAt(1);
        String majorString = ""; String statusString = "";

        //Use a switch statement to determine the resulst for majorString & statusString
        switch(major){
            case 'I': majorString = "Information Management"; break;
            case 'C': majorString = "Computer Science"; break;
            case 'A': majorString = "Accounting"; break;
        }

        switch(status){
            case '1': statusString = "Freshman"; break;
            case '2': statusString = "Sophomore"; break;
            case '3': statusString = "Junior"; break;
            case '4': statusString = "Senior"; break;
        }

        //Print the results
        System.out.println(majorString + " " + statusString);
    }    
}
