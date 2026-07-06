package OnlineAsessmentQ;

//Problem Statement
//
//Title:
//Longest Valid Parentheses
//
//Difficulty:
//Medium
//
//Problem Description:
//Given a string s consisting of only the characters '(' and ')', return the length of the longest
// valid (well-formed) parentheses substring.
//A valid substring is one where every opening parenthesis '(' has a matching closing parenthesis ')',
// and the pairs are properly nested.

import java.util.Stack;

public class PM_1 {
    public static void main(String[] args){
        String s1 = "(()(())()()";
        System.out.println(longestValidParentheses(s1));


    }

    static int longestValidParentheses(String s1) {
        int longestValid = 0;
        Stack <Integer> stack = new Stack<>(); // the reason why stack is set to integer is that it will contain the index which are integer numbers
        stack.push(-1);// pushing -1 at the first to avoid edge case where the first element itself is a valid string gets ignored becoz ( we started stack frm 0)
        for(int i = 0; i < s1.length(); i++){
            if(s1.charAt(i) == '('){
                stack.push(i);
            }else{
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i); // acts as base if the entire stack becomes empty
                }else{
                    longestValid = Math.max(longestValid,i-stack.peek());
                }
            }
        }
        return longestValid;
    }
}
