package Practice;

public class OddorEven {
    public static void main(String[] args) {
        int n = 129043822;
        if((n & 1) == 1){ // in binary every odd number ends with 1 . doing AND(&) with n verifies if n's LSB is 1 or not
            System.out.println("it is odd");
        }else{
            System.out.println("it is even");
        }
        String name = "Yajnesh";
        name = "Raj";
        System.out.println(name);
    }
}
