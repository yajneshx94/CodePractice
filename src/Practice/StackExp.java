package Practice;

import java.util.Stack;

public class StackExp {
    public static void main(String[] args) {
        Stack <String> stack = new Stack<>();
        Stack <Integer> stackn = new Stack<>();
//        stack.push("win");
//        stack.push("rise");
//        stack.push("ace");
//        stack.push("accomplish");
//        stack.pop();
//        stack.peek();
//        stack.pop();
//        System.out.println(stack);
        stackn.push(-1);
        stackn.push(0);
        stackn.push(1);
        stackn.pop(); // 1 gets pop
      //  stackn.push(-1);
//        stackn.push(-1);
//        stackn.push(-1);
        int i = 1;
        System.out.println(i-stackn.peek()); // 0 is at top of the stack
    }
}
