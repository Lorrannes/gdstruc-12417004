public class Quiz_1 {
    public static void main(String[] args) {
        int[] numbers = {25, -3, 5, 10, 38, 62, 20, -8, 173, 65};

        System.out.println("Before Bubble Sort (Descending):");
        printArray(numbers);

        bubbleSortDescending(numbers);

        System.out.println("\nAfter Bubble Sort (Descending):");
        printArray(numbers);

        int[] numbers2 = {25, -3, 5, 10, 38, 62, 20, -8, 173, 65};

        System.out.println("\n\nBefore Selection Sort (Descending - Find Smallest):");
        printArray(numbers2);

        selectionSortSmallestToEnd(numbers2);

        System.out.println("\nAfter Selection Sort (Descending - Find Smallest):");
        printArray(numbers2);
    }

    private static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    private static void bubbleSortDescending(int[] array) {
        int lastUnsortedIndex = array.length - 1;

        while (lastUnsortedIndex > 0) {
            for (int i = 0; i < lastUnsortedIndex; i++) {
                if (array[i] < array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                }
            }
            lastUnsortedIndex--;
        }
    }

    private static void selectionSortSmallestToEnd(int[] array) {
        int lastUnsortedIndex = array.length - 1;

        while (lastUnsortedIndex > 0) {
            int smallestIndex = 0;

            for (int i = 1; i <= lastUnsortedIndex; i++) {
                if (array[i] < array[smallestIndex]) {
                    smallestIndex = i;
                }
            }

            int temp = array[lastUnsortedIndex];
            array[lastUnsortedIndex] = array[smallestIndex];
            array[smallestIndex] = temp;

            lastUnsortedIndex--;
        }
    }
}
