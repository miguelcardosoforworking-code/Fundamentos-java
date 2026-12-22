import java.util.Scanner;
public class simuladormercado {
    public static void main(String[] args) {
         System.out.println("Bem vindo ao mercado! Você tem R$100 disponiveis para gastar.");
         int dinheiro = 100;
         int preco;
         String alimento;
         int quantidade;
         Scanner scanner = new Scanner(System.in);
         System.out.print("Qual item você gostaria de comprar? ");
         alimento = scanner.nextLine();
         System.out.print("Qual é o preço de cada item? ");
         preco = scanner.nextInt();
         System.out.print("Quantos(as) "+alimento+" você comprou? ");
         quantidade = scanner.nextInt();
         System.out.println("Você comprou "+quantidade+" "+alimento+"/s");
         double troco = dinheiro - (preco * quantidade);
         System.out.print("Seu troco é de R$"+troco+". \nObrigado por comprar na nossa loja!");
         scanner.close();
    }
}
