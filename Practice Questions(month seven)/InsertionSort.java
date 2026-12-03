public class InsertionSort {
      public static void main(String[] args) {
            int[] array = {5, 2, 4, 6, 1, 3};
            System.out.println(insertionSort(array)); //-> returns 9, becomes {1, 2, 3, 4, 5, 6}

            int[] alreadySorted = {1, 2, 3};
            System.out.println(insertionSort(alreadySorted)); //-> returns 0, remains {1, 2, 3}
      }

      public static int insertionSort(int[] array) {
            int counter = 0;
            for (int index = 1; index < array.length; index++) {
                  int mainElement = array[index];
                  int checkIndex = index - 1;

                  while (checkIndex >= 0 && array[checkIndex] > mainElement) {
                        counter++;
                        array[checkIndex + 1] = array[checkIndex];
                        checkIndex--;
                  }
                  if (checkIndex >= 0) {
                        counter++; 
                  }
                  array[checkIndex + 1] = mainElement;
            }
            return counter;
      }


}
