public class Honda extends Carro {

    public Honda(String modelo, String marca) {
        super(modelo, "Honda");

    }

    @Override
    public void acelerar() {
        System.out.println("O carro " + getModelo() + " da marca " + getMarca() + " está acelerando.");

    }

}
