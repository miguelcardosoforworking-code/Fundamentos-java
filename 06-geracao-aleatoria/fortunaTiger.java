import java.util.Random;
public class fortunaTiger {
    public static void main(String[] args) {
        System.out.println("Tigrinho");
        Random random = new Random();
        boolean soltouCarta;
        soltouCarta = random.nextBoolean();
        if (soltouCarta){
            System.out.println("Não deu a carta!");
        }else{
            System.out.println("Deu a carta!!");
        }
    }
}
