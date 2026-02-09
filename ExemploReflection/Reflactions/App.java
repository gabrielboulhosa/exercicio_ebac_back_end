import java.lang.reflect.Field;

public class App {
    public static void main(String[] args) {

        ClasseComAnotacao clazz = new ClasseComAnotacao();

        for (Field fields : clazz.getClass().getDeclaredFields()) {
            if (fields.isAnnotationPresent(Tabela.class)) {
                Tabela ano = fields.getAnnotation(Tabela.class);
                System.out.println("=======================================");
                System.out.println("Valor da anotação: " + ano.value());

                System.out.println("=========================================");
                System.out.println("Nome da propriedade: " + fields.getName());

                System.out.println("=========================================");
            }
        }
    }
}
