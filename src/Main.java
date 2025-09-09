import Utilitarios.Utilitarios;
import dominio.Funcionario;
import dominio.Pessoa;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;


public class Main {

    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static ArrayList<Funcionario> listaFuncionarios;

    public static void main(String[] args) {

        listaFuncionarios = new ArrayList<>();

        try{
            Main.menu();
        }catch (IOException e){
            System.out.println("Ocorreu um erro na execução. Reinicie o programa.");
        }
    }

    private static void menu() throws IOException {
        int opcao = 0;
        do {
            System.out.println("================================================");
            System.out.println("================== Bem-Vindo(a) ================");
            System.out.println("=========== Teste Prático - Projedata ==========");
            System.out.println("Selecione uma opção abaixo: ");
            System.out.println("[1] - Inserir todos os funcionários.");
            System.out.println("[2] - Remover funcionário “João”.");
            System.out.println("[3] - Imprimir todos os funcionários.");
            System.out.println("[4] - Adicionar 10% de aumento de salário aos funcionários.");
            System.out.println("[5] - Agrupar os funcionários por função em um MAP.");
            System.out.println("[6] - Imprimir funcionários agrupados por função.");
            System.out.println("[7] - Imprimir funcionários que fazem aniversário no mês 10 e 12.");
            System.out.println("[8] - Imprimir funcionário com a maior idade.");
            System.out.println("[9] - Imprimir a lista de funcionários por ordem alfabética.");
            System.out.println("[10] - Imprimir total do salário dos funcionários.");
            System.out.println("[11] - Imprimir quantos salários mínimos ganha cada funcionário.");
            System.out.println("[0] - Sair");
            System.out.print("Opção: ");

            opcao = Integer.parseInt(reader.readLine());

            switch (opcao) {
                case 1:
                    System.out.println("Inserindo funcionários...");
                    preencherFuncionarios();
                    Utilitarios.pausar();
                    break;
                case 2:
                    System.out.println("Funcionário “João” removido");
                    Utilitarios.pausar();
                    break;
                case 3:
                    System.out.println("Imprimindo funcionarios.");
                    imprimirFuncionarios();
                    Utilitarios.pausar();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    Utilitarios.pausar();
            }
        } while (opcao != 0);
    }


    private static void preencherFuncionarios(){
        listaFuncionarios.addAll(Utilitarios.obterFuncionarios());
    }

    private static void imprimirFuncionarios() {
        if (listaFuncionarios.isEmpty()){
            System.out.println("Nenhum funcionário foi ainda inserido.");
        }else {
            listaFuncionarios.forEach(funcionario -> {
                System.out.println(funcionario.getNome() + " - "
                        + funcionario.getSalario() + " - "
                        + funcionario.getFuncao() + " - "
                        + funcionario.getDataNascimento());
            });
        }
    }


}