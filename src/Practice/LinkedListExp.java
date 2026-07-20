package Practice;

import java.util.LinkedList;

public class LinkedListExp {

    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public static void main(String[] args) {
        LinkedList<String> LL = new LinkedList<>();

        // stack mimic
//        LL.push("a");
//        LL.push("b");
//        LL.push("c");
//        LL.push("d");
//        LL.pop(); // remove value based on LIFO

        System.out.println(LL); // prints what is the current value of it in this line

        // queue mimic
        LL.offer("a");
        LL.offer("b");
        LL.offer("c");
        LL.offer("e"); //.offer(); adds value
         // removes value based on FIFO

        LL.add(3,"d");
        LL.remove("c");

        System.out.println(LL.peekLast());

        System.out.println(LL);

    }
}
