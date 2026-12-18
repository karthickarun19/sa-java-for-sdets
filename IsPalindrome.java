 public class IsPalindrome {
     public boolean isPalindrome(String s) {
         int left = 0, right = s.length() - 1;
         while (left < right) {
             while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
             while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
             if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                 return false;
             }
             left++;
             right--;
        }
         return true;
    }

     public static void main(String[] args) {
         IsPalindrome palindromeChecker = new IsPalindrome();
         String test1 = "A man, a plan, a canal: Panama";
         String test2 = "race a car";
         System.out.println("\"" + test1 + "\" is a palindrome? " + palindromeChecker.isPalindrome(test1));
         System.out.println("\"" + test2 + "\" is a palindrome? " + palindromeChecker.isPalindrome(test2));
     }
 }