import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String cliente;
        double telefone;
        int produto, quantidade, preco;


        System.out.println("BEM VINDO AO SUPERGÁS CARMO DA CACHOEIRA ");

        System.out.println("Qual o seu nome: ");
        cliente = sc.nextLine();

        System.out.println(cliente + " por gentileza seu número de telefone para contato: ");
        telefone = sc.nextDouble();

        System.out.println("NOSSOS PRODUTOS: ");
        System.out.println("CÓDIGOS");
        System.out.println("1        GÁS R$ 110.00 ");
        System.out.println("2        ÁGUA GALÃO 20 LITROS R$ 15.00");
        System.out.println("3        MANGUEIRA GÁS R$ 30.00");
        System.out.println("4        REGULADOR GÁS R$ 25.00");
        System.out.println();
        System.out.println("CONFORME AOS CÓDIGOS, DIGITE O NÚMERO QUE CORRESPONDE AO SEU PRODUTO: ");
        produto = sc.nextInt();

        if (1 <= 0) {

        }

        sc.close();

    }
}