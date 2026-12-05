package semana7.questao6;

public class CaptureExececao {

    void main() {
        try {
            try {
                int resultado = 130 / 0;

            } catch (ArithmeticException e) {
                throw new Exception("Erro ao realizar o cálculo.", e);
            }

        } catch (Exception e) {
            IO.println("Nova exceção: " + e.getMessage());
            IO.println("Causa original: " + e.getCause());
        }
    }
}
