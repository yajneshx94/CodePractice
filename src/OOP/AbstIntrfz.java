package OOP;
// HERE I IMPLEMENT  ABSTRACTION WITH INTERFACE
interface AbstIntrfz {
    public void lock();
    public void lockMechanism();
    public void doorMechanism();
    public void doorFrame();
    public void key();
}

//abstract class Mechanism implements AbstIntrfz{
//    public void lockMechanism(){
//        System.out.println("A unique pattern of strong metal sits in a place until it is triggered for either open or close");
//    }
//    public void doorMechanism(){
//        System.out.println("the door mechanism is something that sometimes move either push or pull or either side and some down to upwards");
//    }
//}
//
//abstract class Frame extends Mechanism{
//    public void doorFrame(){
//        System.out.println("the door frame is built with a strong foundation that provides the base support");
//    }
//}
//
//class Objects extends Frame{
//    public void lock(){
//        System.out.println("the lock is the finished product");
//    }
//    public void key(){
//        System.out.println("the key is the one that unlocks the lock");
//    }
//}

class Mechanism implements AbstIntrfz{
    public void lock(){
        System.out.println("the lock is the finished product");
    }
    public void key(){
        System.out.println("the key is the one that unlocks the lock");
    }
    public void lockMechanism(){
        System.out.println("A unique pattern of strong metal sits in a place until it is triggered for either open or close");
    }
    public void doorMechanism(){
       System.out.println("the door mechanism is something that sometimes move either push or pull or either side and some down to upwards");
    }
    public void doorFrame(){
        System.out.println("the door frame is built with a strong foundation that provides the base support");
    }
}

class Main{
    public static void main(String[] args) {
        Mechanism obj = new Mechanism();
        obj.lockMechanism();
        obj.doorMechanism();
        obj.doorFrame();
        obj.lock();
        obj.key();
    }
}
