public class LargestPalindromeString {

    public static void main(String[] args) {
        // Dry run input: "adaebcdjdcbetggte"
        // The longest palindrome substring in this example is "tggt" of length 4.
        String A = "adaebcdjdcbetggte";

        String result = longestPalindrome(A);

        System.out.println("Longest Palindrome: " + result);
        System.out.println("Length: " + result.length());
    }

    // Find the actual longest palindrome substring using center expansion.
    // Time Complexity: O(n^2)
    // Space Complexity: O(n) due to substring allocations.
    public static String longestPalindrome(String A) {
        String ans = "";

        // Odd-length palindromes: center at a character
        for (int i = 0; i < A.length(); i++) {
            int P1 = i - 1;
            int P2 = i + 1;
            String palindrome = expand(A, P1, P2);

            if (palindrome.length() > ans.length()) {
                ans = palindrome;
            }
        }

        // Even-length palindromes: center between characters
        for (int i = 0; i < A.length() - 1; i++) {
            int P1 = i;
            int P2 = i + 1;
            String palindrome = expand(A, P1, P2);

            if (palindrome.length() > ans.length()) {
                ans = palindrome;
            }
        }

        return ans;
    }

    // Expand from the given boundaries and return the palindrome substring.
    public static String expand(String A, int P1, int P2) {
        while (P1 >= 0 && P2 < A.length() && A.charAt(P1) == A.charAt(P2)) {
            P1--;
            P2++;
        }

        // substring from P1 + 1 to P2 is the largest palindrome found.
        return A.substring(P1 + 1, P2);
    }
}