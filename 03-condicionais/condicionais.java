import java.util.Scanner;
public class condicionais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a sua idade:");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Você é adulto!");
        } else{
            System.out.println("Você é criança!");
        }
    }
}
