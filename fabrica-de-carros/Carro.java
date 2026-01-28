public class Carro {
    public String tipo;
    public String nome;

    public Carro(String tipo, String nome) {
        this.tipo = tipo;
        this.nome = nome;
    }

    public void info() {
        System.out.println("Carro: " + nome + " | Tipo: " + tipo);
    }

    public void dirigir() {
        System.out.println(nome + " está rodando na estrada!");
    }
}
