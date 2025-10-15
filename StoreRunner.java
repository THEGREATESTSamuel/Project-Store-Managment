import java.util.Scanner;

public class StoreRunner {
  public static void main(String[] args) {



Toy Dinosaur = new Toy(12, 26.5, true, "Tyrannosaurus", "Mattel", false);
Book JurassicPark = new Book(2, 35.0, true, "Science Fiction", "Jurassic Park", 400, "Michael Crichton");

System.out.println(Dinosaur.toString());
    System.out.println();
    System.out.print(JurassicPark.toString());

Dinosaur.setSpeciesName("Allosaurus");
Dinosaur.setQuantity(-2); //Demonstrates use of if statement in Items class.
        System.out.println();//used for space between different objects and their attributes being printed.

    System.out.println(Dinosaur.toString());

    JurassicPark.setTitle("Bone Wars");
        System.out.print(JurassicPark.toString());


    


    
  }
}