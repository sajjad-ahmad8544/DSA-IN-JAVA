public class interfaceClass {
    public static void main(String[] args){

        // Queen q = new Queen();
        // q.moves();

        Bear b = new Bear();
        b.eatPlants();
        b.eatMeat();
        
    }
}

interface ChessPlayer{
    void moves();
}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal (in all 4 dirns)");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right");
    }
}

class King implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal - (by 1 step)");
    }
}


//Interface 1
interface Herbivore{
    void eatPlants();
}

//Interface 2
interface Carnivore{
    void eatMeat();
}

//Class implementing multiple interfaces
class Bear implements Herbivore, Carnivore{

    public void eatPlants(){
        System.out.println("Bear eats plants");
    }

    public void eatMeat(){
        System.out.println("Bear eats meat");
    }
}