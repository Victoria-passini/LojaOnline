import javax.naming.ldap.PagedResultsResponseControl;
import java.util.ArrayList;
import java.util.Scanner;

public class MainDaLoja {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //aqui eu estou criando uma lista para meu carrinho de compras

        ArrayList<SistemaDaLoja> carrinho = new ArrayList<>();


        // aqui eu estou imprimindo um mensagem na tela
        System.out.print("Bem Vindo a Loja de Produtos Eletronicos!\n");

        int opcao = -1;
       while (opcao != 0){

           System.out.println("Escolha uma opcao:");

           System.out.println(" 1 - Televisão  | Preço de R$ 2.500,00");
           System.out.println(" 2 - Celular    | Preço de R$ 4.000,00 ");
           System.out.println(" 3 - Radio      | Preço de R$ 9.000,00");
           System.out.println(" 4 - Tablet     | Preço de R$ 3.500,00 ");
           System.out.println(" 5 - Video Game | Preço de R$ 8.000,00 ");
           System.out.println(" 0 - Finalizar Compra ");

           opcao = input.nextInt();

           switch (opcao){
               case 1:
                   Televisao televisao = new Televisao();
                   carrinho.add(televisao);
                   System.out.println(" Televisao adicionada ao carrinho !");
                   break;

                   case 2:
                       Celular celular = new Celular();
                       carrinho.add(celular);
                       System.out.println(" Celular adicionada ao carrinho !");
                       break;
                       case 3:
                           Radio radio = new Radio();
                           carrinho.add(radio);
                           System.out.println("Radio adicionada ao carrinho !");
                           break;

                           case 4:
                               Tablet tablet = new Tablet();
                               carrinho.add(tablet);
                               System.out.println("Tablet adicionada ao carrinho !");
                               break;

                           case 5:
                               VideoGame videoGame = new VideoGame();
                               carrinho.add(videoGame);
                               System.out.println("VideoGame adicionada ao carrinho !");
                               break;


                               case 0:

                                   System.out.println("Processando o encerramento sa sua compra !");
                                   break;

                                   default:
                                       System.out.println("Opção invalida, escolha um numero valido ! ");
                                       break;



           }





       }

       double totalGeral= 0.0;
       System.out.println("Itens Comprados");
       for(SistemaDaLoja produto : carrinho) {
           totalGeral += produto.precoDoProduto;
           System.out.println(produto.nomeDoProduto + "| Preço: R$ " + produto.precoDoProduto);
       }

           System.out.println("Valor total da sua compra " + totalGeral);

       }
    }

