public class StringOperations {

    public static void main(String[] args) {

        String A = "aBcdE";

        StringBuilder result = solve(A);

        System.out.println(result);
    }

    public static StringBuilder solve(String A) {

        StringBuilder B = new StringBuilder(A + A);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < B.length(); i++) {

            char ch = B.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                continue;
            }
            else if (ch == 'a' || ch == 'e' || ch == 'i' ||
                     ch == 'o' || ch == 'u') {

                result.append("#");
            }
            else {
                result.append(ch);
            }
        }

        return result;
    }
}