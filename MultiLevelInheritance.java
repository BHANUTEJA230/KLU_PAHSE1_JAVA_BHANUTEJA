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
class son extends father{
    void earn1(){
        System.out.println("money");
    }
}
public class MultiLevelInheritance {
    public static void main(String[] args){
        son s = new son();
        s.earns();
        s.earn();
        s.earn1();
    }
}