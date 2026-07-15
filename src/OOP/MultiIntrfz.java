package OOP;

interface MultiIntrfz {
    void mobile();
    void lockScreen();
}

interface MultiIntrfz2{
    void laptop();
    void sleepmode();

}

class user implements MultiIntrfz,MultiIntrfz2{
    public void laptop() {
        System.out.println("lenovo thinkbook");
    }

    public void sleepmode() {
        System.out.println("laptop in sleep mode");
    }

    public void mobile() {
        System.out.println("IQOO neo 7 pro, samsung a74");
    }
    public void lockScreen(){
        System.out.println("the secure layer between a user and basic access to my mobile");
    }
}

class Main1{
    public static void main(String[] args) {
        user obj1 = new user();
        obj1.laptop();
        obj1.lockScreen();
        obj1.mobile();
        obj1.sleepmode();
    }
}