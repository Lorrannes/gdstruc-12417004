public class Quiz_5 {

    public static int skipStrideSearch(int[] array, int searchValue) {
        int stride = 2;

        for (int i = 0; i < array.length; i += stride) {
            if (array[i] == searchValue) {
                return i;
            }
        }

        for (int i = 1; i < array.length; i += stride) {
            if (array[i] == searchValue) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {5, 8, 3, 9, 2, 7, 1, 4, 6};

        System.out.println("Testing Skip-Stride Search Algorithm");
        System.out.println("Array: " + java.util.Arrays.toString(numbers));

        System.out.println("\nSearching for 7:");
        int result1 = skipStrideSearch(numbers, 7);
        System.out.println("Result: " + (result1 == -1 ? "Not found" : "Found at index " + result1));

        System.out.println("\nSearching for 5:");
        int result2 = skipStrideSearch(numbers, 5);
        System.out.println("Result: " + (result2 == -1 ? "Not found" : "Found at index " + result2));

        System.out.println("\nSearching for 6:");
        int result3 = skipStrideSearch(numbers, 6);
        System.out.println("Result: " + (result3 == -1 ? "Not found" : "Found at index " + result3));

        System.out.println("\nSearching for 10 (not in array):");
        int result4 = skipStrideSearch(numbers, 10);
        System.out.println("Result: " + (result4 == -1 ? "Not found" : "Found at index " + result4));
    }
}

