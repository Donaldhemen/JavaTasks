public class CleanPalindrome {
    
       public static void main(String[] args) {
        String test1 = "A man, a plan, a canal: Panama";
        String test2 = "race a car";
        String test3 = "";

        System.out.println(isPalindrome(test1)); // true
        System.out.println(isPalindrome(test2)); // false
        System.out.println(isPalindrome(test3)); // true
      }

     public static boolean isPalindrome(String s) {
            String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            int left = 0;
            int right = cleaned.length() - 1;
      
            while (left < right) {
                  if (cleaned.charAt(left) != cleaned.charAt(right)) {
                  return false;
                  }
                  left++;
                  right--;
            }
            return true;      
     }
     
}
