package arrays;

public class MaxInt {
    public static void main(String[] args) {
        int[] arr = {23,43,53,21,11,85,47,9,58,38};
        System.out.println(newmx(arr));

    }
    //this uses for loop
    static int max(int[] arr){
        int l = arr[0];
        for(int i = 0;i<arr.length;i++){
            if(arr[i] > l){
                l = arr[i];
            }
        }
        return l;
    }

    //this uses enhanced for loop
    static int newmx(int[] arr){
        int m = arr[0];
        for(int a : arr){
            if(a > m){
                m = a;
            }
        }
        return m;
    }
}
