package semana7.questao5;

public class Pessoa {
    private int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException(
                    "Idade inválida! Informe uma idade entre 0 e 150."
            );
        }

        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}
