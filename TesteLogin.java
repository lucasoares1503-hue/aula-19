
import java.util.Scanner;

public class TesteLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaLogin sistema = new SistemaLogin();

        System.out.println("=== SISTEMA DE LOGIN ===");
        System.out.print("Digite o seu usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("Digite a sua senha: ");
        String senha = scanner.nextLine(); 

        try {
           
            sistema.fazerLogin(usuario, senha); 
            
        } catch (LoginInvalidoException e) {
            
            System.out.println("\nAcesso Negado: Credenciais incorretas.");
        } finally {
            scanner.close(); 
        }
    }
}