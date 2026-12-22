import java.util.Scanner;
public class metodoprintf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a sua idade: ");
        int idade = scanner.nextInt();
        System.out.print("Digite sua renda: ");
        double renda = scanner.nextDouble();
        System.out.printf("Seu nome é %s e você tem %d anos\nAtualmente sua renda é de R$ %.2f!%n", nome, idade, renda);
        scanner.close();
    }
}
