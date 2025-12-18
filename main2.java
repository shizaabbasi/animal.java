class animal{
    void eat(){
        System.out.println("eating animal class eat method");
    }
}
class lion extends animal{
    void roar(){
        System.out.println("roar lion class roar method");
    }
}
class babylion extends lion{
    void weep(){
        System.out.println("weeping babylion class weep method");
    }
}
class main2{
    public static void main(String[] args) {
        babylion obj=new babylion();
        obj.weep();
        obj.roar();
        obj.eat();
    }
}