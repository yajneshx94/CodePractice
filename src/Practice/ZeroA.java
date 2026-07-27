package Practice;

public class ZeroA {
    public static void main(String[] args) {
        int[] arr = {0,1,0,2,13};
        moveZeroes(arr);
    }

    static void moveZeroes(int[] nums) {
        int insertPos = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[insertPos];
                nums[insertPos] = temp;
                insertPos++;
            }
        }
    }

}
