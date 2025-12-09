package Poly;

public class Runtime {

    public static void main(String args[]){

        Animal a = new Animal();
        a.sound();

        Dog d = new Dog();
        d.sound();

        Animal run = new Dog();
        run.sound();
    }
}
