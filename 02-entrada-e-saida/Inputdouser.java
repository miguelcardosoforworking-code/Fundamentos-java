import java.util.Scanner;
public class Inputdouser{
    public static void main(String []args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Informe o seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Informe a sua idade: ");
        int idade = scanner.nextInt();
        System.out.print("Informe sua expectativa salarial: ");
        int salario = scanner.nextInt();
        System.out.print("Olá "+nome+", você tem "+idade+" anos e sua expectativa salarial é de R$"+
        salario);
        scanner.close();
    }
}
