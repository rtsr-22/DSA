package Problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeaderInArray {
    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};
        List<Integer> leaders = new ArrayList<>();

        int n = arr.length;
        int maxFromRight = arr[n - 1]; // last element is always a leader
        leaders.add(maxFromRight);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                maxFromRight = arr[i];
                leaders.add(maxFromRight);
            }
        }

        // Since we traversed from the end, reverse the list
        Collections.reverse(leaders);
        System.out.println("Leaders: " + leaders);
}
}