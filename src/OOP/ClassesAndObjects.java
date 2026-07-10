package OOP;

public class ClassesAndObjects {
    int a = 199;
    int b = 1;
// to create a object of ClassesAndObject
    public static void main(String[] args) {
        ClassesAndObjects obj = new ClassesAndObjects();
        System.out.println(obj.a + obj.b);
        joke obj3 = new joke();
        obj3.dong = 10; //class attributes changed using the objected we created
        System.out.println(obj3.dong);
        System.out.println(obj3.bastard + obj3.sike);
    }
//    multiple objects
//    ClassesAndObjects obj1 = new ClassesAndObjects();
//    ClassesAndObjects obj2 = new ClassesAndObjects();
//    System.out.println(obj1.a + obj2.b);

}

