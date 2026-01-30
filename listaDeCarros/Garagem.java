import java.util.ArrayList;
import java.util.List;

public class Garagem<T extends Carro> extends Carro {

    private List<T> carros = new ArrayList<>();

    public Garagem(T carro) {
        super(carro.getModelo(), carro.getMarca());
        addCarro(carro);

    }

    public void addCarro(T carro) {
        carros.add(carro);
    }

    @Override
    public void acelerar() {
        for (T carro : carros) {
            carro.acelerar();
        }
    }

}
