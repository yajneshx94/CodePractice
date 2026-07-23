package Practice;

public class Prime {
    public static void main(String[] args) {
        /*
        to test
        use
        1000003(prime),9999991(prime),1000023(not a prime)
         */
     //   System.out.println(isPrime(2392979));
      //  testwhile(20);
      //  testwhile(20.50f);
        testwhile1(10);
        testfor(10);

    }

    static void testfor(int n){
        for(int i = 1; i <= n; i++){
            System.out.print(i + " ");
        }
    }


    static void testwhile1(int n){
        int i = 1;
        while( i <= n ){
            System.out.println(i);
            i++;
        }
    }

    static void testwhile(int n){
        while( n > 0 ){
            System.out.println(n);
            n--;
        }
    }

    static void testwhile(float n){
        while( n > 0 ){
            System.out.println(n);
            n--;
        }
    }

    static boolean isPrime(int a){
        if(a <= 1){
            return false;
        }
        int c = 2;
        while(c*c<=a){
            if(a%c==0){
                return false;
            }
            c=c+1;
        }
        return true;
    }
}
