// Online Java Compiler
// Use this editor to write, compile and run your Java code online
//import java.util.*;
public class Palindrome {
  public static void main(String[] args) {
    String str = "madam";
    boolean result = IsPalindrome(str);
    System.out.println(result);

    // Dry run:
    // i=0, j=4 -> 'm' == 'm'
    // i=1, j=3 -> 'a' == 'a'
    // i=2, j=2 -> loop ends, return true
  }

  // Check whether the input string is a palindrome using two pointers.
  // Time Complexity: O(n)
  // Space Complexity: O(1)
  public static boolean IsPalindrome(String str){
    int i = 0;
    int j = str.length() - 1;

    while(i < j){
      if(str.charAt(i) != str.charAt(j)){
        return false;
      }
      i++;
      j--;
    }

    return true;
  }
}