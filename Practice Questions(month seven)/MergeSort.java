import java.util.Arrays;

public class MergeSort {
      public static void main(String[] args){
            int[] array= {38,27,43,3,9,82,10};
            mergeSort(array);
            System.out.println(Arrays.toString(array));//-> [3, 9, 10, 27, 38, 43, 82]

            int[] emptyArray = {};
            mergeSort(emptyArray);
            System.out.println(Arrays.toString(emptyArray));//-> []

            int[] singleElementArray = {4};
            mergeSort(singleElementArray);
            System.out.println(Arrays.toString(singleElementArray));//-> [4]

      }

      public static void mergeSort(int[] array) {
            if (array == null || array.length < 2) {
                  return;
            }

            int mid = array.length / 2;
            int[] left = new int[mid];
            for (int index = 0; index < mid; index++) {
                  left[index] = array[index];
            }
            int[] right = new int[array.length - mid];
            for (int index = mid; index < array.length; index++) {
                  right[index - mid] = array[index];
            }

            mergeSort(left);
            mergeSort(right);

            int[] merged = merge(left, right);

            for (int i = 0; i < array.length; i++) {
                  array[i] = merged[i];
            }
      }  
      
      public static int[] merge(int[] a, int[] b) {
    
       int[] merged = new int[a.length + b.length];
       int aIndex = 0, bIndex = 0, mergedIndex = 0;

       while (aIndex < a.length && bIndex < b.length) {
           if (a[aIndex] < b[bIndex]) {
               merged[mergedIndex] = a[aIndex];
               mergedIndex++;
               aIndex++;
           } else {
               merged[mergedIndex] = b[bIndex];
               mergedIndex++;
               bIndex++;
           }
       }

       while (aIndex < a.length) {
           merged[mergedIndex] = a[aIndex];
           mergedIndex++;
           aIndex++;
       }

       while (bIndex < b.length) {
           merged[mergedIndex] = b[bIndex];
           mergedIndex++;
           bIndex++;
       }

       return merged;
   }
}
