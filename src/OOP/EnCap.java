package OOP;

class EnCap {
    private int ding;
    private String dong;

    public int getDing(){
        return ding;
    }
    public void setDing(int ding){
        this.ding = ding;
    }
    public String getDong(){
        return dong;
    }
    public void setDong(String dong){
        this.dong = dong;
    }
}

class test{
    public static void main(String[] args) {
        EnCap obj = new EnCap();
        obj.setDing(104);
        obj.setDong("tanuyaju");
        System.out.println(obj.getDing() + " : " + obj.getDong());

    }
}
