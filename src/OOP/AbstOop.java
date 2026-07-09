package OOP;

abstract class AbstOop {
    public abstract void lock(int a);
    public void key(){
        System.out.println("this is a key method from abstract class AbstOop");
    }
}

class door extends AbstOop{
    // since i confrimed that i will be making a lock method in AbstOop class
    // i have to declare the class in the door ( subclass )
    public void lock(int a){
        System.out.println("this is the body of lock method frm class AbstOop defined in class door " + a);
    }
}

class main{
    public static void main(String[] args) {
        door obj1 = new door();
        obj1.key();
        obj1.lock(5);
    }
}
