import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        int numero;
        String agencia;
        String nome;
        double saldo;
        String saudacao;
        System.out.println("Por favor, digite o número da agência: ");
        agencia = scanner.next();
        System.out.println("Por favor, digite o número da conta: ");
        numero = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Por favor, digite o nome do titular da conta: ");
        nome = scanner.nextLine();
        System.out.println("Por favor, digite o saldo da conta: ");
        saldo = scanner.nextDouble();
        saudacao = "Olá " + nome + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo " + saldo + " já está disponível para saque.";
        System.out.println(saudacao);
        
    
    }

}