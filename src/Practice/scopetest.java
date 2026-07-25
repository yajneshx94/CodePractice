package Practice;

import java.util.Arrays;

public class scopetest {
    static int x = 100;
    public static void main(String[] args) {
        final int a = 10; // final before int makes it a fixed value;
        {
            //System.out.println(a+1);
        //    int b = 123;
        //    int x = 10; // this is shadowing in java where the x is already made
            //    outside and a new x is made inside that new x will overshadow the
            //    old x value .
        //    System.out.println("x declared inside " + x);
            // the update of a stays in this scope
        }
        fuckstaticx(1,2,3,4,5,5,6);

    }

    static void fuckstaticx(int x){
        System.out.println(x);
    }

    static void fuckstaticx(int ...a){ // this ... makes array for the inputs just have to be values separated by commas
        System.out.println(Arrays.toString(a));
    }
}

