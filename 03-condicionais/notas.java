import java.util.Scanner;
public class notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a sua nota: ");
        int nota = scanner.nextInt();
        String passouOuNao = (nota>=60)?"Passou":"Reprovou";
        System.out.println(passouOuNao);
        scanner.close();
    }
}
