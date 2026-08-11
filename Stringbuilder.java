

public class Stringbuilder {
  public static void main(String[] args) {
      // StringBuilder is mutable, so append modifies the same object.
      StringBuilder sb = new StringBuilder("Hello");
      sb.append("World");
      System.out.println(sb);

      // Dry run:
      // Start: "Hello"
      // After append("World"): "HelloWorld"
  }

  // StringBuilder append is efficient for repeated concatenation.
  // Time Complexity: O(n + m) for appending a string of length m to an existing string of length n.
  // Space Complexity: O(n + m) for the resulting internal buffer as needed.
}