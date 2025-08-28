package Problems;



public class CheckIfSorted {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 3};
        boolean isSorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                isSorted = false;
                break;
            }
        }

        if (isSorted) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not sorted");
        }
    }
}

