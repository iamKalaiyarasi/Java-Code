package Poly;

public class Compiletime {

    public int fun(int a){
        return a;
    }

    public double fun(double a, double b){
        return a+b;
    }

    public String fun(String a, String b, String c){
        return a+b+c;
    }


    public static void main(String args[]){

        Compiletime c = new Compiletime();
        System.out.println(c.fun(1));
        System.out.println(c.fun(9, 10));
        System.out.println(c.fun("a", "b","c"));

    }
}
