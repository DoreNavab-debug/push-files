class Cacl
{
    public int add(int n1,int n2){
        return n1 + n2 ;
    }
     public int sub(int n1,int n2){
        return n1 - n2 ;
    }
}


public class Demo {
    public static void main(String[] args) {
       Cacl obj = new Cacl();
       int r1 = obj.add(3, 44);
       int r2 = obj.sub(3, 44);
       System.out.println(r2);
       System.out.println(r1);
    }
}