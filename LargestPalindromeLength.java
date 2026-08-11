// Online Java Compiler
// Use this editor to write, compile and run your Java code online

public class LargestPalindromeLength {
  public static void main(String[] args) {
    // Input string for the dry run example
    String str = "adaebcdjdcbetggte";

    // Expected longest palindrome lengths in this string:
    // "ada" has length 3, "jdcbetggte" contains "tggt" length 4.
    int length = LargestPalindrome(str);
    System.out.println(length);
  }

  // Find the length of the longest palindrome substring using center expansion.
  // We check both odd-length and even-length palindromes.
  // Time Complexity: O(n^2)
  // Space Complexity: O(1)
  public static int LargestPalindrome(String str){
    int ans = 1;

    // odd-length palindromes: center at a character
    for(int i = 1; i < str.length() - 2; i++){
      int P1 = i - 1;
      int P2 = i + 1;
      int len = expand(str, P1, P2);
      ans = max(ans, len);
    }

    // even-length palindromes: center between two characters
    for(int i = 0; i < str.length() - 2; i++){
      int P1 = i;
      int P2 = i + 1;
      int len = expand(str, P1, P2);
      ans = max(len, ans);
    }

    return ans;
  }

  // Expand around the given center indices until the palindrome property breaks.
  // Returns the palindrome length for the center defined by P1 and P2.
  public static int expand(String str, int P1, int P2){
    while(P1 >= 0 && P2 < str.length() && str.charAt(P1) == str.charAt(P2)){
      P1--;
      P2++;
    }
    return P2 - P1 - 1;
  }

  // Return the larger of two integers.
  public static int max(int len, int ans){
    if(len > ans){
      return len;
    }
    return ans;
  }
}