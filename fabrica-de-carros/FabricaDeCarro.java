// ISSO É A FACTORY!
// A Factory é uma classe que CRIA objetos para você

public class FabricaDeCarro {

    // Este método cria um carro baseado no tipo que você pedir
    public static Carro criarCarro(String tipo) {

        // Se pedir um carro econômico
        if (tipo.equals("economico")) {
            System.out.println("Criando um Carro Econômico...\n");
            return new CarroEconomico();
        }

        // Se pedir um carro esportivo
        if (tipo.equals("esportivo")) {
            System.out.println("Criando um Carro Esportivo...\n");
            return new CarroEsportivo();
        }

        // Se pedir algo que não existe
        System.out.println("Tipo de carro não encontrado!");
        return null;
    }
}
