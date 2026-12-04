package chapter_4.exercises;

import java.util.Scanner;

public class exercise17{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Prompt the user to enter the month and year
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter a month: ");
        String month = sc.nextLine();

        //Use a switch case to display the results
        switch(month){
            case "Jan": System.out.println(month +" has 31 days"); break;
            case "Feb": 
                if((year % 4) == 0){
                    System.out.println(month + " has 29 days"); 
                } else if(((year % 100) == 0) || ((year % 400) == 0)){
                    System.out.println(month + " has 29 days");
                } else {
                    System.out.println(month + " has 28 days");
                }
                break;
            case "Mar": System.out.println(month + " has 31 days"); break;
            case "Apr": System.out.println(month + " has 30 days"); break;
            case "May": System.out.println(month + " has 31 days"); break;
            case "Jun": System.out.println(month + " has 30 days"); break;
            case "Jul": System.out.println(month + " has 31 days"); break;
            case "Aug": System.out.println(month + " has 31 days"); break;
            case "Sep": System.out.println(month + " has 30 days"); break;
            case "Oct": System.out.println(month + " has 31 days"); break;
            case "Nov": System.out.println(month + " has 30 days"); break;
            case "Dec": System.out.println(month + " has 31 days"); break;
            default: System.out.println(month + " is not a correct month name");

            }
    }
}