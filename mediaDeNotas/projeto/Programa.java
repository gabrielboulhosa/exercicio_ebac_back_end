import java.util.Scanner;

public class Programa {
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        Notas notas = new Notas();
        Integer matematica = validaMatematica();
        notas.setMatematica(matematica);
        Integer portugues = validaPortugues();
        notas.setPortugues(portugues);
        Integer ciencias = validaCiencias();
        notas.setCiencias(ciencias);
        Integer historia = validaHistoria();
        notas.setHistoria(historia);
        notas.calculaMedia();

        scan.close();

    }

    private static Integer validaHistoria() {
        System.out.println("Digite a nota de historia:");
        Integer result = scan.nextInt();
        return result;
    }

    private static Integer validaCiencias() {
        System.out.println("Digite a nota de ciencias:");
        Integer result = scan.nextInt();
        return result;
    }

    private static Integer validaPortugues() {
        System.out.println("Digite a nota de português:");
        Integer result = scan.nextInt();
        return result;
    }

    private static Integer validaMatematica() {
        System.out.println("Digite a nota de matemática:");
        Integer result = scan.nextInt();
        return result;
    }
}
