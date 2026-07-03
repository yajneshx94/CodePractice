package arrays;

import java.util.HashSet;
import java.util.Set;

public class PairSum {
    public static void main(String[] args) {
        int[] arr = {3,5,2,8,5,2};
        sum(arr,7);

    }

    static void sum(int[] arr,int target){
        Set<Integer> testi = new HashSet<>();
        System.out.print("Pairs with sum " + target + ": ");
        for(int num : arr){
            int comp = target - num;
            if(testi.contains(comp)){
                System.out.print("(" + num + "," + comp + ") ");
            }
            testi.add(num);
        }
        System.out.println();
    }
}
