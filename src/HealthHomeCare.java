import java.util.Scanner;

public class HealthHomeCare {
    static FilaPacientes filaMonitora = new FilaPacientes();
    static FilaPacientes filaAtencao = new FilaPacientes();
    static Scanner e = new Scanner(System.in);
    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("------------HealthHomeCare-----------");
            System.out.println("""
                    [1] Registro
                    """);
            opcao = e.nextInt();





            System.out.println();

            }

    }
}
