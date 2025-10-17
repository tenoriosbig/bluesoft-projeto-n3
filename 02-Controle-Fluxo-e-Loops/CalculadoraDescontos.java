import java.util.Scanner;

public class CalculadoraDescontos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Entrada de dados
        System.out.print("Valor total da compra: R$ ");
        double valorCompra = sc.nextDouble();
        
        System.out.println("Escolha a forma de pagamento:");
        System.out.println("1 - À vista em dinheiro/PIX");
        System.out.println("2 - À vista no cartão de crédito");
        System.out.println("3 - Em 2x no cartão");
        System.out.println("4 - Em 3x ou mais no cartão");

        int opcao = sc.nextInt();

        double valorFinal = valorCompra;
        int numParcelas = 1;
        String descricaoPagamento = "";        
