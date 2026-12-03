import java.util.Arrays;

public class MergeSortedArrays {

   public static void main(String[] args){
    int[] a1 = {1, 3, 5};
    int[] b1 = {2, 4, 6, 8};
    int[] result = merge(a1, b1); //{1,2,3,4,5,6,8}
    System.out.println(Arrays.toString(result)); //{1,2,3,4,5,6,8}

    System.out.println(Arrays.toString(merge(new int[]{}, new int[]{1}))); //{1}

    System.out.println(Arrays.toString(merge(new int[]{1,1}, new int[]{1}))); //{1,1,1}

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
