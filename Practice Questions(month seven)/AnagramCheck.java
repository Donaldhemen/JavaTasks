public class AnagramCheck {
      public static void main(String[] args) {
        

        System.out.println(isAnagram("listen", "silent")); // true
        System.out.println(isAnagram("car", "rat")); // false
        System.out.println(isAnagram("aab", "abb")); // false
      }

     public static boolean isAnagram(String a, String b) {
            if (a.length() != b.length()) {
                  return false;
            }

            int[] count = new int[26];

            for (int index = 0; index < a.length(); index++) {
                  count[a.charAt(index) - 'a']++;
                  count[b.charAt(index) - 'a']--;
            }

            for (int index = 0; index < 26; index++) {
                  if (count[index] != 0) {
                        return false;
                  }
            }

            return true;
      }

}
