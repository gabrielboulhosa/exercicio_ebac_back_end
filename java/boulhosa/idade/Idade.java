package idade;

/**
 * Classe para comparar idade
 */
public class Idade {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void eValido() {
        if (idade < 18) {
            System.out.println("O usuario: " + getNome() + " " + "É menor de idade");
        } else {
            System.out.println("O usuario: " + getNome() + " " + "É maior de idade");
        }
    }
}
