package semana7.questao5;

public class main {
    void main() {
        try {
            Pessoa pessoa = new Pessoa(82);
            IO.println("Idade: " + pessoa.getIdade());

        } catch (IdadeInvalidaException e) {
            IO.println(e.getMessage());
        }
    }
}
