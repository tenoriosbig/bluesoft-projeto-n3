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

        // 2. Switch para cálculo
        switch(opcao) {
            case 1:
                valorFinal = valorCompra * 0.9;
                descricaoPagamento = "À vista em dinheiro/PIX (10% de desconto)";
                break;
            case 2:
                valorFinal = valorCompra * 0.95;
                descricaoPagamento = "À vista no cartão de crédito (5% de desconto)";
                break;
            case 3:
                valorFinal = valorCompra;
                numParcelas = 2;
                descricaoPagamento = "2x no cartão (sem juros)";
                break;
            case 4:
                valorFinal = valorCompra * 1.1;
                descricaoPagamento = "Parcelamento com juros de 10%";
                // Validação do número de parcelas
                do {
                    System.out.print("Digite a quantidade de parcelas (3 a 10): ");
                    numParcelas = sc.nextInt();
                } while (numParcelas < 3 || numParcelas > 10);
                break;
            default:
                System.out.println("Opção inválida!");
                return;
        }       
                // 3. Exibição do resumo
        System.out.println("\n--- Resumo da Compra ---");
        System.out.println("Valor inicial da compra: R$ " + valorCompra);
        System.out.println("Opção de pagamento: " + descricaoPagamento);
        System.out.println("Valor final a pagar: R$ " + valorFinal);
        
                if(opcao == 3 || opcao == 4) {
            double valorParcela = valorFinal / numParcelas;
            System.out.println("Detalhamento das parcelas:");
            for(int i = 1; i <= numParcelas; i++) {
                System.out.printf("Parcela %d: R$ %.2f%n" , i , valorParcela);
            }
        }

        sc.close();
    }
}
