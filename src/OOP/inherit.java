package OOP;

class inherit {
    protected int a = 100;
    public void newyear(){
        System.out.println("Happy new year 2026");
    }
}

class month extends inherit{
    int b = 50 + a;
    public void newyear(){
        super.newyear();
        System.out.println("march 2026");
    }

}

class week extends month{
    public void newyear(){
        super.newyear();
        System.out.println("september 2026");
    }
    public static void main(String[] args) {
        inherit obj1 = new month();
        week obj2 = new week();
        obj2.newyear();
        System.out.println("My world");
    }
}

/*
ACCESS PARENT ATTRIBUTE
class Animal {
  String type = "Animal";
}

class Dog extends Animal {
  String type = "Dog";

  public void printType() {
    System.out.println(super.type); // Access parent attribute
  }
}

public class Main {
  public static void main(String[] args) {
    Dog myDog = new Dog();
    myDog.printType();
  }
}


Call Parent Constructor
Use super() to call the constructor of the parent class. This is especially useful for reusing initialization code.

class Animal {
  Animal() {
    System.out.println("Animal is created");
  }
}

class Dog extends Animal {
  Dog() {
    super();       --------// Call parent constructor
    System.out.println("Dog is created");
  }
}

public class Main {
  public static void main(String[] args) {
    Dog myDog = new Dog();
  }
}



class OuterClass {
  int x = 10;

  class InnerClass {
    int y = 5;
  }
}

public class Main {
  public static void main(String[] args) {
    OuterClass myOuter = new OuterClass();
    OuterClass.InnerClass myInner = myOuter.new InnerClass();
    System.out.println(myInner.y + myOuter.x);
  }
}


class OuterClass {
  int x = 10;

  class InnerClass {
    public int myInnerMethod() {
      return x;
    }
  }
}

public class Main {
  public static void main(String[] args) {
    OuterClass myOuter = new OuterClass();
    OuterClass.InnerClass myInner = myOuter.new InnerClass();
    System.out.println(myInner.myInnerMethod());
  }
}

 */