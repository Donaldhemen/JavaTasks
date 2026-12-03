public class TwoSum {
      public static void main(String[] args) {
            System.out.println(java.util.Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); //-> {0, 1}
            System.out.println(java.util.Arrays.toString(twoSum(new int[]{3, 2, 4}, 6))); //-> {1, 2}
            System.out.println(java.util.Arrays.toString(twoSum(new int[]{1, 2}, 10))); //-> {-1, -1}

      }
      
      public static int[] twoSum(int[] array, int target) {
            for (int index = 0; index < array.length; index++) {
                  for (int checkIndex = index + 1; checkIndex < array.length; checkIndex++) {
                        if (array[index] + array[checkIndex] == target) {
                              return new int[]{index, checkIndex};
                        }
                  }
            }
            return new int[]{-1, -1};
      }

}
