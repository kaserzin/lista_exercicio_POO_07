package semana7.questao4;
import java.util.Scanner;

public class IndiceArra {
    void main() {

        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            IO.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = entrada.nextInt();
        }

        IO.print("Digite o indice que deseja acessar: ");
        int indice = entrada.nextInt();

        try {
            IO.println("Número encontrado: " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            IO.println("Erro: indice invalido! O array possui indices de 0 a 4.");
        }

        entrada.close();
    }
}
