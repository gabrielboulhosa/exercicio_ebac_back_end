package idade;

/**
 * Programa principal para demonstrar o uso da classe Idade.
 * Cria instâncias de Idade e valida os dados.
 */

public class Programa {
    /**
     * Método principal que executa o programa.
     *
     * @param args Argumentos de linha de comando (não utilizados neste programa).
     */
    public static void main(String[] args) {
        Idade idade = new Idade();
        idade.setNome("pedro");
        idade.setIdade(18);
        idade.eValido();
        idade = Calculo();

    }

    /**
     * Cria uma nova instância de Idade com dados específicos.
     * 
     * @return nova instância de Idade configurada
     */
    private static Idade Calculo() {
        Idade idade2 = new Idade();
        idade2.setNome("pedro pires");
        idade2.setIdade(15);
        idade2.eValido();
        return idade2;
    }

}
