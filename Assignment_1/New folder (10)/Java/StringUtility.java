package Java;
import java.util.Arrays;
import java.util.Scanner;

public class StringUtility {
    //Definning Append function
    public static String append(String str, String toAppend) {
	str=str+" "+toAppend;// str as new appended string
        return str;
    } 
    //Count function to count no. of words in a given string  
    public static int count(String str)// returns integer value
    {
       int len=str.length();
       int count=0;
       for(int i=0;i<len;i++)
       {
        char c = str.charAt(i);
        //condition for counting spaces 
        if(c==' ')
        {
            count++;

        }
        

       }
       return count+1;//no.of words is 1 more than spaces(eg.single word)

    }
    //Methord to replace a word in the string with a new word
    public static String replace(String str,String oldword,String newword)
    {
        String result = "";
        String temp = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != ' ') { // if string contains spaces
                temp = temp + ch;
            } else {
                if (temp.equals(oldword)) {//if statement for detection of oldword which we  will replace
                    result = result + newword + " ";//replacement of new word with old word
                } else {
                    result = result + temp + " "; // no new word
                }
                temp = "";
            }
        }
        //string not contains spaces
        if (temp.equals(oldword)) {
            result = result + newword;
        } else {
            result = result + temp;
        }

    return result;
    }

   //function to check  string is palindrome or not 
    public static Boolean isPalindrome(String str)
    {
        
        String text=str.replaceAll("\\s+", "").toLowerCase();//Remove spaces and convert the string to lower case
        int left=0;
        int right=text.length()-1;
        for (left = 0, right = text.length() - 1; left < text.length() / 2; left++, right--) {//comparing left half with right half
        if (text.charAt(left) != text.charAt(right)) {
            return false;// stop checking if only one character is different
        }}
        return true;
    }
    //function to splice the give string form the given point
    public static String splice(String str, int start, int length) 
    {
        
        if (start < 0 || start >= str.length()) return "Invalid start index!";//check if the given length to slice is not greater then the given string
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if (i < start || i >= start + length) {
                result += str.charAt(i);//adding each char from start to start+length to a string result
            }
        }
        return result;
    }
    //function to split the give string according to spaces
    public static void split(String str)
    {
        String word = "";
        System.out.println("Splitted string:");

        for (int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if (ch != ' ')
            {
                word = word + ch;  // build word
            } 
            else 
            {
                System.out.println(word);
                word = "";         // reset for next word
            }
        }

        // print the last word 
        if (word.length() > 0) 
        {
            System.out.println(word);
        }
    }
    //function to find the char that is rpeated maximum time
    public static char MaxRepeatingCharacter(String str)
    {
        int maxCount = 0;
        char maxChar = ' ';
        for (int i = 0; i < str.length(); i++) {
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) count++;//count occurance of ith index word 
            }
            if (count > maxCount)//if the count is more then the maximun count till find then change the maxCount
            {
                maxCount = count;
                maxChar = str.charAt(i);
            }
        }
        return maxChar;
    }
    
    //Sorting  according to alphabetical order
    public static String sort(String str) {
        char[] arr = str.toCharArray();//converting to character array to access individual letter
        //Bubble sorting
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) // using their ASCII/Unicode values
                {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        String sorted = "";
        for (char c : arr) sorted += c;
        return sorted;
    }
    //function takes a string and an integer shift amount (n)
    public static String shift(String str, int n) {
        int len = str.length();
        if (len == 0) return str;
        n = n % len;
        String shifted = "";
        for (int i = n; i < len; i++) shifted += str.charAt(i);
        for (int i = 0; i < n; i++) shifted += str.charAt(i);
        return shifted;
    }
    //function to reverse the given string 
    public static String reverse(String str) {
        String rev = "";//Take an another string
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        return rev;
    }
}
