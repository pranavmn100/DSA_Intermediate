
public class ToggleCaseStrings {
  public static void main(String[] args) {
      String str = "Hel1LO2";
      StringBuilder result = toggleCharacters(str);
      System.out.println(result);

      // Dry run:
      // 'H' -> 'h', 'e' -> 'E', 'l' -> 'L', '1' stays '1', 'L' -> 'l', 'O' -> 'o', '2' stays '2'
      // Result: "hEL1lo2"
  }

  // Toggle case for alphabetic characters while preserving digits and other symbols.
  // Time Complexity: O(n)
  // Space Complexity: O(n) due to the output StringBuilder.
  public static StringBuilder toggleCharacters(String str){
    StringBuilder sb = new StringBuilder();

    for(int i = 0; i < str.length(); i++){
      char ch = str.charAt(i);

      if(ch >= 'A' && ch <= 'Z'){
        // Convert uppercase to lowercase by adding 32.
        sb.append((char)(ch + 32));
      }
      else if(ch >= 'a' && ch <= 'z'){
        // Convert lowercase to uppercase by subtracting 32.
        sb.append((char)(ch - 32));
      }
      else{
        // Non-alphabetic characters remain unchanged.
        sb.append(ch);
      }
    }
    return sb;
  }
  
  }