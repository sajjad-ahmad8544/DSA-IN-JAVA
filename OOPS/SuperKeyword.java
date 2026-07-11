public class SuperKeyword {
    public static void main(String[] args) {
       Horse h1 = new Horse(); 
       System.out.println(h1.skinColor);
    }
}



class Animal{
    String skinColor;
    Animal(){
        System.out.println("animal constructor is called");
    }
}

class Horse extends Animal{
    Horse(){
        super.skinColor = "Brown";
        System.out.println("Horse constructor is called");
    }
}

