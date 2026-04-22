import java.util.ArrayList;
import java.util.List;


public class palindrome {
   
    static boolean checkIfPalindrome(String strValue) {
        boolean assertion = true;
        List<String> leftToright = new ArrayList<>();

        for (int i = 0; i < strValue.length(); i++) {
            char left = strValue.charAt(i);
            int j = strValue.length() - 1 - i;
            char right = strValue.charAt(j);
            System.out.println("Left: " + left + ", Right: " + right);
            if (left != right) {
                assertion = false;
                break;
            }
        }
        return assertion;
    }


    public static void main(String[] args) {
        System.out.print(checkIfPalindrome("casa")+"\n");
        System.out.print(checkIfPalindrome("level")+"\n");
        System.out.print(checkIfPalindrome("noon")+"\n");

    }
}

