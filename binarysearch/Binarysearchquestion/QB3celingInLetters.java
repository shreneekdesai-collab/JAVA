package binarysearch.Binarysearchquestion;

public class QB3celingInLetters {
    public static void main(String[] args) {
        char[] arr = {'c', 'f', 'j'};
        char x = 'z';
        System.out.println(findGreatest(arr, x));  // should return 'c'
    }

    static char findGreatest(char[] arr, char x) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + end / 2;

            if (x < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        // If not found, wrap around (circular array)
        return arr[start];
    }
}
