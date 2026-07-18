package Practice;

import java.util.Scanner;

public class CaseChecker {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter a word : " );
        String s = in.next().trim();
        System.out.print("enter which letter index : " );
        int b = in.nextInt();
        if(b < 0 || b >= s.length()){
            System.out.println("invalid index");
            return;
        }
        char a = s.charAt(b);
        if(a >= 'a' && a <= 'z'){
            System.out.println("lowercase");
        }else if( a >= 'A' && a <= 'Z'){
            System.out.println("uppercase");
        }else{
            System.out.println("not a alphabet");
        }
    }
}
