package Practice;

public class Recurrence {
    public static void main(String[] args) {
      //  repeatednum(458575355,5);
      //  reverseNum(987654321);
      //  testswitch('z');
        swap1(2,3);

    }

    static void repeatednum(int num, int target){
        int count = 0;
        int rem;
        while(num>0){
            rem = num%10;
            if(rem == target){
                count++;
            }
            num = num/10;
        }
        System.out.println(count);
    }

    static void reverseNum(int n){
        int re = 0;
        int l = 0;
        while(n>0){
            l = n % 10; // removes only the last digit frm n
            re = re*10 + l; // adds the last digit to re at each visit and *10 makes it clear
            n = n / 10; // removes last digit for each visit
        }
        System.out.println(re);
    }

    static void testswitch(char a){
        switch(a) {
            case 'o':
                System.out.println("this is case 1");
                break;
            case 't':
                System.out.println("this is case 2");
                break;
            case 'r':
                System.out.println("this is case 3");
                break;
            default:
                System.out.println("this is default");
        }
    }

    //without temp

    static void swap(int a,int b){
        System.out.println(a + " " + b);
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println(a + " " + b);
    }

    static void swap1(int a,int b){
        System.out.println(a + " with temp " + b);
        int temp = b;
        b = a;
        a = temp;
        System.out.println(a + " " + b);
    }



}
