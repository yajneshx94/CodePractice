package arrays;

public class BSRecursion {
    public static void main(String[] args) {
        int[] arr = {12,15,23,26,35,37,41,65,86,89};
        System.out.println(search(arr,0, arr.length,23));
        /*
        ele | index
        12 -> 0
        15 -> 1
        23 -> 2
        26 -> 3
        35 -> 4
        37 -> 5
        41 -> 6
        65 -> 7
        86 -> 8
        89 -> 9
         */

    }

    static int search(int[] arr, int s, int e, int target){
        //base condition
        if(s > e){
            return -1;
        }
        int m = s + (e - s)/2;
        if(arr[m] == target){
            return m;
        }
        if(arr[m] > target){
            return search(arr,s, m-1, target);
        }
        return search(arr, s+1, e, target);
    }
}
