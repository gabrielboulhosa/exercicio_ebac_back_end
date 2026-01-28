// COMO USAR A FACTORY
// Este é o programa principal que você vai executar

public class Main {

    public static void main(String[] args) {

        System.out.println("========== FACTORY PATTERN ==========\n");

        // USANDO A FACTORY PARA CRIAR CARROS

        // 1. Criando um carro econômico
        Carro carro1 = FabricaDeCarro.criarCarro("economico");
        carro1.info();
        carro1.dirigir();

        System.out.println("\n-------------------\n");

        // 2. Criando um carro esportivo
        Carro carro2 = FabricaDeCarro.criarCarro("esportivo");
        carro2.info();
        carro2.dirigir();

        System.out.println("\n=====================================");
    }
}
