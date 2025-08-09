import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();
        DecimalFormat df = new DecimalFormat("#.00");
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== Conversor de valors ===");
            System.out.println("1. BRL → USD");
            System.out.println("2. USD → BRL");
            System.out.println("3. BRL → EUR");
            System.out.println("4. EUR → BRL");
            System.out.println("5. BRL → JPY");
            System.out.println("6. JPY → BRL");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            double valor;
            double resultado;

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor em BRL: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("BRL", "USD", valor);
                    System.out.println("Valor em USD: " + df.format(resultado));
                    break;
                case 2:
                    System.out.print("Digite o valor em USD: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("USD", "BRL", valor);
                    System.out.println("Valor em BRL: " + df.format(resultado));
                    break;
                case 3:
                    System.out.print("Digite o valor em BRL: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("BRL", "EUR", valor);
                    System.out.println("Valor em EUR: " + df.format(resultado));
                    break;
                case 4:
                    System.out.print("Digite o valor em EUR: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("EUR", "BRL", valor);
                    System.out.println("Valor em BRL: " + df.format(resultado));
                    break;
                case 5:
                    System.out.print("Digite o valor em BRL: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("BRL", "JPY", valor);
                    System.out.println("Valor em JPY: " + df.format(resultado));
                    break;
                case 6:
                    System.out.print("Digite o valor em JPY: ");
                    valor = scanner.nextDouble();
                    resultado = converter.converter("JPY", "BRL", valor);
                    System.out.println("Valor em BRL: " + df.format(resultado));
                    break;
                case 7:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}
