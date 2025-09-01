package Problems;

import java.util.HashSet;

public class NearbyDuplicateChecker {

    

    public static boolean duplicateValue(int[] arr, int k){
        
        HashSet<Integer> set = new HashSet<>();

        for(int i =0; i< arr.length;i++){
            if(set.contains(arr[i])){
                return true;
            }
        
            set.add(arr[i]);

            if(i>=k){
                set.remove(arr[i-k]);
            }
        
        }
        return false;

    }

    public static void main(String[] args) {
        int[] arr = {2,3,5,6,4,8};

        if(duplicateValue(arr, 1)){
            System.out.println("Yes");
        }
        else{
            System.out.println("no");
        }
    }

}

