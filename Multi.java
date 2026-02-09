class Animal{
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal{
    void bark() {
        System.out.println("Dog is barking");
    }
}

class BabyDog extends Dog{
    void weep() {
        System.out.println("BabyDog is weeping");
    }
}

public class Multi{
    public static void main(String args[]) {
        BabyDog d=new BabyDog();
        d.eat();
        d.weep();
        d.bark();
    }
}