package sorting.question;

public class Find_all_duplicate_in_an_array {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        findDuplicates(arr);
    }

    static void findDuplicates(int[] arr) {
        // Cyclic sort
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if (arr[i] != arr[correctIndex]) {
                swap(arr, i, correctIndex);
            } else {
                i++;
            }
        }

        System.out.print("Duplicates: ");
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j + 1) {
                System.out.print(arr[j] + " ");
            }
        }
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
