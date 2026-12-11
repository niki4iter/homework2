class MathUtils{
    static int add(int a,int b){
        return a+b;
    }
}
class Counter{
    static int count=0;
    Counter(){
        count++;
    }
}
class Constants{
    static final double PI=3.14159;
}
public class Main2{
    public static void main(String[] args){
        System.out.println(MathUtils.add(1,2));
        new Counter();
        new Counter();
        new Counter();
        new Counter();
        System.out.println(Counter.count);
        double r=2.0;
        System.out.println(Constants.PI*r*r);
    }
}
