package sorting.question;


public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {0, 2, 3};
        int missing = findMissingNumber(arr);
        System.out.println("Missing number is: " + missing);
    }

    public static int findMissingNumber(int[] arr) {
        int i = 0;

        // Cyclic sort logic
        while (i < arr.length) {
            int correct = arr[i];
            if (arr[i] < arr.length && arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }
        }

        // Find the missing number
        for (int idx = 0; idx < arr.length; idx++) {
            if (arr[idx] != idx) {
                return idx;
            }
        }

        // If all numbers are in place, missing one is n
        return arr.length;
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}


