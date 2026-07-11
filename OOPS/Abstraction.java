public class Abstraction {

    abstract static class Animal{
        abstract void makeSound();  //abstract method

        void eat(){
            System.out.println("Eating...");
        }
    }

    static class Dog extends Animal{
        void makeSound(){
            System.out.println("Bark");
        }
    }
    public static void main(String[] args) {
        Animal a = new Dog();
        a.makeSound();  //Bark
        a.eat();        //Eating...
    }
}
