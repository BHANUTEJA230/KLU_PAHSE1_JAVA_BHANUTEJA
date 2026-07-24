class father{
    void earn(){
        System.out.println("cash");
    }
}
class son extends father{
    void earn1(){
        System.out.println("money");
    }
}
public class SingleInheritance {
    public static void main(String[] args){
        son s = new son();
        s.earn();
        s.earn1();
    }
}