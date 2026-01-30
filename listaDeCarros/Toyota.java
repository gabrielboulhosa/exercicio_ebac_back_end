public class Toyota extends Carro {

    public Toyota(String modelo, String marca) {
        super(modelo, "Toyota");
    }

    @Override
    public void acelerar() {
        System.out.println("O carro " + getModelo() + " da marca " + getMarca() + " está acelerando.");

    }

}
