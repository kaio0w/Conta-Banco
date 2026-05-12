import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();

        System.out.println("Por favor digite sua agência !");
        String agencia = scanner.nextLine();

        System.out.println("Por favor digite seu numero");
        int numero = scanner.nextInt();

        System.out.println("Digite o Saldo");
        double saldo = scanner.nextDouble();

        scanner.close();

       System.out.println("Olá " + nome +
                            ", obrigado por criar uma conta em nosso banco, sua agência é " +
                            agencia +
                            ", conta " + numero +
                            " e seu saldo " + saldo +
                            " já está disponível para saque.");  
    }
}
