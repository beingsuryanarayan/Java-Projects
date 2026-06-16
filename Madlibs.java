import java.util.Scanner;
public class Madlibs{
    public static void main(String[] args){
        String Name;
        String Animal;
        String Place;
        String Food;
        String Adjective;
        String Verb;
        int Number;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Name:");
        Name=sc.nextLine();
        System.out.print("Enter an Animal:");
        Animal=sc.nextLine();
        System.out.print("Enter a Place:");
        Place=sc.nextLine();
        System.out.print("Enter a Food:");
        Food=sc.nextLine();
        System.out.print("Enter an Adjective(funny,weird,awesome):");
        Adjective=sc.nextLine();
        System.out.print("Enter a Verb(run,dance,scream,etc):");
        Verb=sc.nextLine();
        System.out.print("Enter a Number:");
        Number=sc.nextInt();

        //our sentance
        System.out.println("One day, "+Name+" was walking to the college when a giant "+Animal+" appeared");
        System.out.println("The "+Animal+" invited him to the canteen and offered him "+Number+" plates of "+Food+".");
        System.out.println("It was a "+Adjective+" day");
        System.out.println("Suddenly ,they started "+Verb+"ing inside the Library.");
        System.out.println("Everyone at "+Place+" ,canteen  watched in shock,but "+Name+" thought ,it was awesome.");
        sc.close();
    }
}
