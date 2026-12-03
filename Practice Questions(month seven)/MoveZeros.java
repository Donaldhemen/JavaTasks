
import java.util.Arrays;

public class MoveZeros {
      public static void main(String[] args) {
            int[] numbers = {0, 1, 0, 3, 12};
            System.out.println(Arrays.toString(moveZeros(numbers))); //-> [1, 3, 12, 0, 0]
            
            int[] numbers2 = {0, 0};
            System.out.println(Arrays.toString(moveZeros(numbers2))); //-> [0, 0]

            int[] numbers3 = {5};
            System.out.println(Arrays.toString(moveZeros(numbers3))); //-> [5]
      }

      public static int[] moveZeros(int[] array) {
      
            int nonZeroIndex = 0;
            for (int currentIndex = 0; currentIndex < array.length; currentIndex++) {
                  if (array[currentIndex] != 0) {
                        array[nonZeroIndex] = array[currentIndex];
                        nonZeroIndex++;
                  }
            }

            while (nonZeroIndex < array.length) {
                  array[nonZeroIndex] = 0;
                  nonZeroIndex++;
            }

            return array;
      }
}
