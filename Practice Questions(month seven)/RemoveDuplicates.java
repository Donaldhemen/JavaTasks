public class RemoveDuplicates {

      public static void main(String[] args) {
            int[] a = {1, 1, 2, 3, 3, 3, 4};
            int newLength = removeDuplicates(a);
            System.out.println(newLength);
      }

      public static int removeDuplicates(int[] array) {
            if (array == null || array.length == 0) {
                  return 0;
            }

            int uniqueIndex = 1;
            for (int readIndex = 1; readIndex < array.length; readIndex++) {
                  if (array[readIndex] != array[readIndex - 1]) {
                        array[uniqueIndex] = array[readIndex];
                        uniqueIndex++;
                  }
            }

            return uniqueIndex;
      }
}