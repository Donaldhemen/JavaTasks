public class LongestCommonPrefix {
      public static void main(String[] args) {
            String[] stringOne = {"flower", "flow", "flight"};
            String prefix = longestCommonPrefix(stringOne);
            System.out.println(prefix);

            String[] stringTwo = {"dog", "racecar", "car"};
            String prefixTwo = longestCommonPrefix(stringTwo);
            System.out.println(prefixTwo);

            String[] stringThree = {"alone"};
            String prefixThree = longestCommonPrefix(stringThree);
            System.out.println(prefixThree);
      }

      public static String longestCommonPrefix(String[] strs) {
            if (strs == null || strs.length == 0) {
                  return "";
            }

            String prefix = strs[0];
            for (int i = 1; i < strs.length; i++) {
                  while (strs[i].indexOf(prefix) != 0) {
                        prefix = prefix.substring(0, prefix.length() - 1);
                        if (prefix.isEmpty()) {
                              return "";
                        }
                  }
            }
            return prefix;
      }
}
