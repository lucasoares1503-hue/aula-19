import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisaoSegura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                
                System.out.print("Digite o primeiro número inteiro: ");
                int num1 = scanner.nextInt();

                System.out.print("Digite o segundo número inteiro: ");
                int num2 = scanner.nextInt();

                
                double resultado = (double) num1 / num2;

                if (num2 == 0) {
                    throw new ArithmeticException();
                }

             
                System.out.printf("\nSucesso! O resultado da divisão de %d por %d é: %.2f\n", num1, num2, resultado);
                break; 

            } catch (InputMismatchException e) {
                
                System.out.println("Ops! Você não digitou um número inteiro válido. Por favor, tente novamente.\n");
                scanner.nextLine(); 
            } catch (ArithmeticException e) {
                
                System.out.println("Erro: Não é possível dividir um número por zero! Por favor, tente novamente.\n");
            }
        }

        scanner.close();
    }
}