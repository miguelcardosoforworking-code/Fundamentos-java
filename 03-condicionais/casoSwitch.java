import java.util.Scanner;
public class casoSwitch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Que dia é hoje? ");
        String dia = scanner.nextLine();
        switch (dia){
            case "Segunda" -> System.out.println("Ainda é segunda feira, que chato!");
            case "Terça" -> System.out.println("Ainda é terça feira, que chato!");
            case "Quarta" -> System.out.println("Ainda é quarta feira, que chato!");
            case "Quinta" -> System.out.println("Ainda é quinta feira, que chato!");
            case "Sexta" -> System.out.println("Sextou! Partiu churras? ");
            case "Sabado" -> System.out.println("Sabadou!");
            case "Domingo" -> System.out.println("Hoje é domingo, pé de caximbo!");
        }
    }
}
