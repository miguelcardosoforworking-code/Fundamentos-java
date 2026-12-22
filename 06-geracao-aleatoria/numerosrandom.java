import java.util.Random;
public class numerosrandom {
    public static void main(String[] args) {
        System.out.println("---Cara ou coroa--- ");
        Random random = new Random();
        boolean cara;
        cara = random.nextBoolean();
        if(cara){
            System.out.print("Caiu cara!");
        } else{
            System.out.print("Caiu coroa!");
        }
    }
}
