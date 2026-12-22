import java.util.Scanner;
public class repeticaoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome = "";
        while(nome.isEmpty()){
            System.out.print("Informe o seu nome: ");
            nome = scanner.nextLine();
        }
        System.out.println("Olá "+nome);
    }
}
