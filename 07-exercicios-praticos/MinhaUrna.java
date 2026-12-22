import java.util.Scanner;
public class MinhaUrna {
    public static void main(String[] args) {
        System.out.println("---Urna eletronica---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu candidato: (Lula/Bolsonaro mito) ");
        String candidato = scanner.nextLine();
        switch (candidato){
            case "Lula" -> System.out.println("Voto cancelado, petista burro.");
            case "Bolsonaro mito" -> System.out.println("Voto computado com sucesso.");
            default -> System.out.println("Votou nulo");
        }
    }
}
