import java.util.Random;
public class coinflip{
    public static void main (String[] args){
        Boolean isHead;
        Boolean isTale;
        Random rand=new Random();
        isHead=rand.nextBoolean();
        isTale=rand.nextBoolean();
        if(isHead){
            System.out.println("\ncoin1:HEADS");
        }
        else{
            System.out.println("\ncoin1:Tales");
        }
        //istales
          if(isTale){
            System.out.println("\ncoin2:HEADS");
        }
        else{
            System.out.println("\ncoin2:Tales");
        }
    }
}


