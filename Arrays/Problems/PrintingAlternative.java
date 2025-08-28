package Problems;

// public class PrintingAlternative {

//     public static void main(String[] args) {

//         int[] arr = { 5, 2, 3, 4, 5, 6, 7, 8 };

//        for (int i=0; i < arr.length;i+=2){
//       System.out.print(" " +arr[i]);
//        }
//     }
// }

// Iterate Java Program to print alternate elements
// of the array



import java.util.*;

class PrintingAlternative {
    static ArrayList<Integer> getAlternates(int[] arr) {
        ArrayList<Integer> res = new ArrayList<>();
      
        // Iterate over all alternate elements
        for (int i = 0; i < arr.length; i += 2) {
            res.add(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        ArrayList<Integer> res = getAlternates(arr);
        for (int x : res) {
            System.out.print(x + " ");
        }
    }
}
