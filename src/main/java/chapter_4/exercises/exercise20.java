package chapter_4.exercises;
/*4.20 (Process a string) Write a program that prompts the user to enter a string and 
display sits length and its last character */
import java.util.Scanner;

public class exercise20 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Prompt the user to enter in a word
        System.out.print("Enter a word: ");
        String word = sc.nextLine();

        //Find the length of the given word
        int wordLength = word.length();

        //Use the statement below to find the last letter of the given word
        char lastLetter = word.charAt(wordLength - 1);

        //Display the last letter & length of the word 
        System.out.println("Length: " + wordLength);
        System.out.println("Last Letter: " + lastLetter);


    }
}
