package bitwise;

public class OddorEven {
    public static void main(String[] args) {
        int n = 101;
        if(isOdd(n) == true){
            System.out.println("it is odd number");
        }else{
            System.out.println("it is even number");
        }
    }

    static boolean isOdd(int n){
        return (n&1) == 1;
    }
}


