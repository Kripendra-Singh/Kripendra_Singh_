import java.util.Scanner;
// Import the StringUtility class from the 'Java' package
import Java.StringUtility; 

/**
 * Assignment1 is the main application class containing the user interface.
 * It uses the utility methods defined in Java.StringUtility.
 * * NOTE: For this code to compile and run, StringUtility.java must be 
 * in a subdirectory named 'Java' relative to this file.
 */
public class Assignment1 {
    
    // This is the main function
    public static void main(String[] args) {
        // User string input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your initial string:");
        String str = sc.nextLine();
        
        // infinite loop 
        while (true) {
            // Choices of operation
            System.out.println("\n=== Current String: \"" + str + "\" ===");
            System.out.println("=== Choose an Operation ===");
            System.out.println("1. Append (Append a word)");
            System.out.println("2. Count (Count non-space characters)");
            System.out.println("3. Replace (Replace word/substring)");
            System.out.println("4. isPalindrome (Check if palindrome)");
            System.out.println("5. Splice (Remove a substring)");
            System.out.println("6. Split (Split by spaces and print)");
            System.out.println("7. MaxRepeatingCharacter (Find most frequent character)");
            System.out.println("8. Sort (Sort characters alphabetically)");
            System.out.println("9. Shift (Left circular shift)");
            System.out.println("10. Reverse (Reverse the string)");
            System.out.println("11. Print string (Show current string)");
            System.out.println("12. Exit");
            System.out.print("Enter choice (1-12): ");
            
            // Input validation for choice
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 12.");
                sc.nextLine(); // Consume the invalid input
                continue;
            }
            
            int choice = sc.nextInt();
            sc.nextLine(); // Consume the newline character

            // Operation selection switch case
            switch (choice) {
                case 1:
                    System.out.print("Enter text to append: ");
                    String toappend = sc.nextLine();
                    str = StringUtility.append(str, toappend);
                    System.out.println("Result: " + str);
                    break;
                case 2:
                    int count = StringUtility.count(str);
                    System.out.println("Number of non-space characters: " + count);
                    break;
                case 3:
                    System.out.print("Enter the word/substring to replace: ");
                    String oldword = sc.nextLine();
                    System.out.print("Enter the word/substring to replace with: ");
                    String newword = sc.nextLine();
                    str = StringUtility.replace(str, oldword, newword);
                    System.out.println("Result: " + str);
                    break;
                case 4:
                    if (StringUtility.isPalindrome(str)) {
                        System.out.println("The string is a palindrome (ignoring case and spaces).");
                    } else {
                        System.out.println("The string is not a palindrome.");
                    }
                    break;
                case 5:
                    System.out.print("Enter start index: ");
                    if (!sc.hasNextInt()) {
                         System.out.println("Invalid input for start index.");
                         sc.nextLine(); continue;
                    }
                    int start = sc.nextInt();
                    System.out.print("Enter length to remove: ");
                     if (!sc.hasNextInt()) {
                         System.out.println("Invalid input for length.");
                         sc.nextLine(); continue;
                    }
                    int length = sc.nextInt();
                    sc.nextLine();
                    
                    String spliceResult = StringUtility.splice(str, start, length);
                    if (spliceResult.equals("Invalid start index!")) {
                        System.out.println(spliceResult);
                    } else {
                        str = spliceResult;
                        System.out.println("Result: " + str);
                    }
                    break;

                case 6:
                    // The split method prints its output directly
                    StringUtility.split(str);
                    break;
                case 7:
                    char maxfreq = StringUtility.MaxRepeatingCharacter(str);
                    if (maxfreq != ' ') {
                        System.out.println("Maximum repeated character is: " + maxfreq);
                    } else {
                        System.out.println("The string is empty or invalid.");
                    }
                    break;
                case 8:
                    str = StringUtility.sort(str);
                    System.out.println("Sorted string: " + str);
                    break;

                case 9:
                    System.out.print("Enter shift value (positive for left shift): ");
                    if (!sc.hasNextInt()) {
                         System.out.println("Invalid input for shift value.");
                         sc.nextLine(); continue;
                    }
                    int sh = sc.nextInt();
                    sc.nextLine();
                    str = StringUtility.shift(str, sh);
                    System.out.println("Result: " + str);
                    break;

                case 10:
                    str = StringUtility.reverse(str);
                    System.out.println("Reversed string: " + str);
                    break;
                
                case 11:
                    System.out.println("Current string is: " + str);
                    break;
                
                case 12:
                    System.out.println("Exiting application. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 12.");
                    break;
            }
        }
    }
}
