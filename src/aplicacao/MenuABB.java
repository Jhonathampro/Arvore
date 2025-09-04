package aplicacao;

import java.util.Scanner;

public class MenuABB {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        int opcao;
        ABBint abb = new ABBint();
        do{
            System.out.println("0 - sair ");
            System.out.println("1 - inserir valor na ABB ");
            System.out.println("2 - Apresentar ABB (em ordem) ");
            System.out.println("3 - Conta a quantidade de nos do ABB");
            System.out.println("opção: ");
            opcao = le.nextInt();
            switch (opcao){
                case 0:
                    System.out.println("Fechando a execução ");
                    break;
                case 1:
                    System.out.println("Informe o valor a ser inserido");
                    int valor = le.nextInt();
                    abb.root = abb.inserir(abb.root, valor);
                    break;
                case 2:
                    System.out.println("\t Apresentacao da ABB");
                    abb.show(abb.root);
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Quantidade de nos do ABB " + abb.contaNos(abb.root, 0));
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        }while(opcao != 0);
    }
}
