package aplicacao;

import arvore.ABBint;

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
            System.out.println("4 - Procurar o valor");
            System.out.println("5 - Quatidade de comparações para achar um valor");
            System.out.println("6 - Remove nó escolhido");
            System.out.println("7 - Apresente o maior valor dentro de abb");
            System.out.println("8 - Apresente o menor valor dentro de abb");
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
                case 4:
                    System.out.println("Digite o valor a ser procurado");
                    valor = le.nextInt();
                    if (abb.consulta(abb.root, valor) == true){
                        System.out.println("Valor encontrado");
                    } else {
                        System.out.println("Valor não encontrado");
                    }
                    break;
                case 5:
                    System.out.println("Informe o valor a pesquisar");
                    valor = le.nextInt();
                        System.out.println(abb.contaConsulta(abb.root, valor, 0));
                    break;
                case 6:
                    System.out.println("Informe o valor a ser removido");
                    valor = le.nextInt();
                    abb.root = abb.removeValor(abb.root, valor);
                    break;
                case 7:
                    if(abb.root != null){
                    System.out.println("Maior valor da abb " + abb.maximo());
                    } else {
                        System.out.println("Abb vazia");
                    }
                    break;
                case 8:
                    if(abb.root != null){
                        System.out.println("Menor valor da abb " + abb.minimo());
                    } else {
                        System.out.println("Abb vazia");
                    }
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        }while(opcao != 0);
    }


}
