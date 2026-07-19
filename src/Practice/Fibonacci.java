package Practice;

public class Fibonacci {
    public static void main(String[] args) {
//        int n = 10;
//        int a = 0;
//        int b = 1;
//        int c = 2;
//        while(c <= n){
//            int temp = b;
//            b = b+a;
//            a = temp;
//            c++;
//        }
//        System.out.println(b);

       // System.out.println(isArmstrong(153));
        System.out.println(bestArmstrong(93084));

    }
    static boolean isArmstrong(int n){
        //i think not storing n value makes it fail
        int org = n;
        int a = 0;
        while(n>0){
          int r = n%10;
            a = a + (r*r*r);
            n = n/10;
        }
        return a == org;
    }

    static boolean bestArmstrong(int n){
        /*
        here i did nthg special but counting the digits of n and using that inside a built in function to square
        based on it .
         */
        int digits = (int) Math.floor(Math.log10(n)+1) ;
        int org = n;
        int sum = 0;
        while(n > 0){
            int l = n%10;
            sum = sum + (int) Math.pow(l,digits);
            n = n/10;
        }
        return sum == org;
    }
}
