public class inheritance {
    public static void main(String[] args) {
         //Single inheritance
         Dog d = new Dog();
         d.eat();
         d.bark();
         System.out.println();

         //Multilevel inheritance
         Puppy p = new Puppy();
            p.eat();
            p.bark();
            p.weep();
            System.out.println();

            //Hierarchical inheritance
            Cat c = new Cat();
            c.eat();
            c.meow();
            System.out.println();

            //Multiple inheritance using interface
            GermanShephered g = new GermanShephered();
            g.eat();
            g.bark();
            g.play();
            g.protect();

    }
}

class Animal{
    void eat(){
        System.out.println("Animals eats food");
    }
}

// Single inheritance
class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}

//Multilevel inheritance
class Puppy extends Dog{  //Multilevel: Animal -> Dog -> Puppy
    void weep(){
        System.out.println("Puppy weeps");
    }
}

//Hierarchical inheritance
class Cat extends Animal{
    void meow(){
        System.out.println("Cat meows");
    }
}

//Multiple inheritance
interface Pet{
    void play();
}

interface Guard{
    void protect();
}

//Multiple inheritance using interfaces
class GermanShephered extends Dog implements Pet, Guard{
    public void play(){
        System.out.println("German Shephered plays");
    }
    public void protect(){
        System.out.println("German Shephered protects the house");
    }
}

