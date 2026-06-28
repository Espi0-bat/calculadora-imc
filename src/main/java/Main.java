import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final SistemaIMC sistema = new SistemaIMC();

    private static Pessoa ultimaCadastrada = null;
    private static boolean pessoaCadastrada = false;

    public static void main(String[] args) {
        int opcao = -1;

        System.out.println("\n  Bem-vindo ao Sistema de Calculo de IMC!");

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = lerInt("opcao");
                switch (opcao) {
                    case 1  -> cadastrarPessoa();
                    case 2  -> cadastrarAtleta();
                    case 3  -> calcularIMC();
                    case 4  -> exibirHistorico();
                    case 0  -> System.out.println("\n  Encerrando sistema. Ate logo!\n");
                    default -> throw new EntradaInvalidaException("Opcao invalida! Escolha entre 0 e 4.");
                }
            } catch (EntradaInvalidaException e) {
                System.out.println("\n  [ERRO] " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void cadastrarPessoa() {
        System.out.println("\n  --- Cadastro de Pessoa ---");
        String nome   = lerString("Nome");
        int    idade  = lerInt("Idade");
        double peso   = lerDouble("Peso (kg)");
        double altura = lerDouble("Altura (m)");

        ultimaCadastrada = new Pessoa(nome, idade, peso, altura);
        pessoaCadastrada = true;

        System.out.println("\n  Cadastrado: " + ultimaCadastrada.exibirPerfil());

        double alturaQuadrado = CalculadoraRecursiva.potencia(altura, 2);
        System.out.printf("  (Altura ao quadrado: %.4f m2)%n", alturaQuadrado);
    }

    private static void cadastrarAtleta() {
        System.out.println("\n  --- Cadastro de Atleta ---");
        String nome       = lerString("Nome");
        int    idade      = lerInt("Idade");
        double peso       = lerDouble("Peso (kg)");
        double altura     = lerDouble("Altura (m)");
        String modalidade = lerString("Modalidade esportiva");

        ultimaCadastrada = new Atleta(nome, idade, peso, altura, modalidade);
        pessoaCadastrada = true;

        System.out.println("\n  Cadastrado: " + ultimaCadastrada.exibirPerfil());

        double alturaQuadrado = CalculadoraRecursiva.potencia(altura, 2);
        System.out.printf("  (Altura ao quadrado: %.4f m2)%n", alturaQuadrado);
    }

    private static void calcularIMC() {
        if (!pessoaCadastrada) {
            throw new EntradaInvalidaException("Nenhuma pessoa cadastrada. Use a opcao [1] ou [2] primeiro.");
        }
        sistema.processar(ultimaCadastrada);
    }

    private static void exibirHistorico() {
        System.out.println("\n  --- Historico de Calculos ---");
        sistema.exibirHistorico();
    }

    private static void exibirMenu() {
        System.out.println();
        CalculadoraRecursiva.separador();
        System.out.println("   CALCULADORA DE IMC");
        CalculadoraRecursiva.separador();
        System.out.println("   [1] Cadastrar Pessoa");
        System.out.println("   [2] Cadastrar Atleta");
        System.out.println("   [3] Calcular IMC");
        System.out.println("   [4] Ver historico");
        System.out.println("   [0] Sair");
        CalculadoraRecursiva.separador();
        System.out.print("   Opcao: ");
    }

    private static double lerDouble(String campo) {
        System.out.print("  " + campo + ": ");
        try {
            double valor = scanner.nextDouble();
            scanner.nextLine();
            if (valor <= 0)
                throw new EntradaInvalidaException(campo + " deve ser um valor positivo!");
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            throw new EntradaInvalidaException("Digite apenas numeros para \"" + campo + "\".");
        }
    }

    private static int lerInt(String campo) {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine();
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            throw new EntradaInvalidaException("Digite apenas numeros inteiros para \"" + campo + "\".");
        }
    }

    private static String lerString(String campo) {
        System.out.print("  " + campo + ": ");
        String valor = scanner.nextLine().trim();
        if (valor.isEmpty())
            throw new EntradaInvalidaException("O campo \"" + campo + "\" nao pode ser vazio!");
        return valor;
    }
}
