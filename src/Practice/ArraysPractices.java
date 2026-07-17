package Practice;

import java.util.Arrays;

public class ArraysPractices {
    public static void main(String[] args) {
//        String[] flower = {"Rose","Sunflower","Dandalin","Hybiscus"};
//      System.out.println(Arrays.toString(flower));
//        System.out.println(linearStr(flower,"Dandalin"));
//        for(String a : flower){
//            System.out.print(a + " ");
//        }
//        System.out.println("\n"+flower[1]);
        System.out.println();
//        System.out.println(linears(flower));
        //int[] posh = {2,4,7,1,22,5,8,9,10};
//        System.out.println();
//        System.out.println(linears(posh,11));
//        System.out.println();
//        int[] posh1 = {1,2,3,4,5,6,7,8,9,10,11};
//        System.out.println(binarysA(posh1,3));
//        System.out.println();
//        int[] posh2 = {11,10,9,8,7,6,5,4,3,2,1};
//        System.out.println(binarysD(posh2,2));
//        System.out.println(linear3(posh,8));
        // check whether a letter is present or not
//        String sing = "dkdjsabiubwieufwuiefhoiqddocz";
//        System.out.println(findTargetL(sing,'z'));
      //  System.out.println(findmaxind(posh));
//        int[] arr= {0,1,3,0,12};
//        moveZeroes(arr);
//        System.out.println(Arrays.toString(arr));
        String str2 = "hellogillo";
        System.out.println(firstUnique(str2));


    }

    static boolean linears(String[] a){
        for(int i = 0; i < a.length; i++){
            if(a[i].equals("Sunflower")){
                return true;
            }
        }
        return false;
    }

    static boolean linears(int[] a,int target){
        for(int i = 0; i < a.length; i++){
            if(a[i] == target){
                return true;
            }
        }
        return false;
    }

    static int binarysA(int[] a,int target){
        int start = 0;int end = a.length;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(a[mid]==target){
                return mid;
            }
            if(a[mid] < target){
                start = mid+1;
            }else if(a[mid] > target){
                end = mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }

    static int binarysD(int[] a,int target){
        int start = 0;int end = a.length;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(a[mid]==target){
                return mid;
            }
            if(a[mid] < target){
                end = mid-1;
            }else if(a[mid] > target){
                start = mid+1;
            }else{
                return mid;
            }
        }
        return -1;
    }

    static int orderAgnosticBinarySearch(int[] a,int target){
        return -1;
    }

    static int linear3(int[] arr,int target){
        for(int temp : arr){
            if(temp == target){
                return temp;
            }
        }
        return -1;
        // whether using boolean or int , we cannot display the index directly using for each loop
    }

    static boolean linearStr(String[] arr,String target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i].equals(target)){
                return true;
            }
        }
        return false;
    }

    static boolean findTargetL(String str,char target){
        char[] si = str.toCharArray();
        for(char i : si){
            if(i == target){
                return true;
            }
        }
        return false;
    }

    //find min

    static int findminval(int[] arr){
        int min = arr[0];
        for(int i : arr){
            if(min > i){
                min = i;
            }
        }
        return min;
    }

    static int findminind(int[] arr){
        int min = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < min){
                min = i;
            }
        }
        return min;
    }

    static int findmaxval(int[] arr){
        int max = arr[0];
        for(int i : arr){
            if(i > max){
                max = i;
            }
        }
        return max;
    }

    static int findmaxind(int[] arr){
        int max = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > arr[max]){
                max = i;
            }
        }
        return max;
    }

    static void moveZeroes(int[] nums) {
        int insertPos = 0; // position to insert next non-zero element

        // Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[insertPos] = nums[i];
                insertPos++;
            }
        }

        System.out.println(Arrays.toString(nums));

        // Fill remaining positions with zeroes
        while (insertPos < nums.length) {
            nums[insertPos] = 0;
            insertPos++;
        }
    }

    static int firstUnique(String s){
        int[] alpC = new int[26];
        for(int i = 0; i < s.length(); i++){
            alpC[s.charAt(i)-'a']++;
        }

        for(int i = 0; i < s.length(); i++){
            if(alpC[s.charAt(i)-'a'] == 1){
                return i;
            }
        }
        return -1;
    }




}
