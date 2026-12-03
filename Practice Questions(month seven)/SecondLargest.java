
public class SecondLargest {
    public static void main(String[] args) {
        int[] numbers = {4, 9, 2, 9, 7};
        System.out.println(secondLargest(numbers));

        int[] numbers2 = {1, 2};
        System.out.println(secondLargest(numbers2));

        int[] numbers3 = {5, 5, 5};
        System.out.println(secondLargest(numbers3));
    }

    public static int secondLargest(int[] array) {
        int largest = array[0];
        int secondLargest = array[1];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > largest) {
                secondLargest = largest;
                largest = array[i];
            } else if (array[i] > secondLargest && array[i] != largest) {
                secondLargest = array[i];
            }
        }
        return secondLargest;
    }
}