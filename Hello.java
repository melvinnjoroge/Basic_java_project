import java.util.Scanner;

public class Hello{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // Prompt user for their name
        System.out.print("Enter your name:");
        // Read user input
        String name = input.nextLine();
        // Print output message
        System.out.println("Hello" + name);
        // close scanner
        input.close();    
    }
    }

    