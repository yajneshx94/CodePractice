package Practice;

public class MathTest {
    public static void main(String[] args) {
        int a = 4;
        int b = 9;
//        System.out.println(a+b);
//        System.out.println(a-b);
//        System.out.println(a*b);
//        System.out.println(b/a); // quotient (how many times the number is divided by a)
//        System.out.println(b%a); // remainder
//        System.out.println(a++); // print current a (a = 4) then a++ = 5
//        System.out.println(++a); // increment the a = 6 (which became 5 at a++)
//        System.out.println(a--); // print the current a (a = 6 ) then a-- = 5
//        System.out.println(--a); // decrement the current a (a=5) to a-- = 4

        double c = 4.6;
        double e = 2.3;
        System.out.println(Math.abs(e));
        System.out.println(Math.max(c,e));
        System.out.println(Math.min(a,b));
        System.out.println(Math.exp(a));
        double pi = Math.PI;
        System.out.printf("%.2f",pi); // . (dot) is very important
        System.out.println(Math.addExact(a,b));
        System.out.println(Math.subtractExact(a,b));
        System.out.println(Math.multiplyExact(a,b));
        System.out.println(Math.ceil(c));
        System.out.println(Math.floor(e));
        System.out.println(Math.pow(c,e));
        System.out.println(Math.sqrt(c));
        System.out.println(Math.cbrt(123123));
        System.out.println(Math.log(150));
        System.out.println(Math.log10(150));

    }
}
