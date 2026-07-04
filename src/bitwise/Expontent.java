package bitwise;

import java.util.Scanner;

// fastest way to calculate exponential in log n times . even for a power 1000 it takes 10 loop not 1000
public class Expontent {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a,b;
        System.out.print("enter base : ");
        a = in.nextInt();
        System.out.print("enter power : ");
        b = in.nextInt();
        System.out.println(expo(a,b)); //125
    }

    static int expo(int base, int pow){
        int answer = 1;
        while(pow>0){
            if((pow&1)==1){
                answer = base*answer;
            }
            base = base*base;
            pow = pow>>1;
        }
        return answer;
    }
}
