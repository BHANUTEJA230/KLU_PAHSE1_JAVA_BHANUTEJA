class grandfather{
    void earns(){
        System.out.println("Land");
    }
}
class father extends grandfather{
    void earn(){
        System.out.println("cash");
    }
}
class son extends grandfather{
    void earn1(){
        System.out.println("money");
    }
}
public class HierarchialInheritance {
    public static void main(String[] args){
        son s = new son();
        s.earns();
        s.earn1();
        System.out.println();
        father f = new father();
        f.earns();
        f.earn();
    }
}