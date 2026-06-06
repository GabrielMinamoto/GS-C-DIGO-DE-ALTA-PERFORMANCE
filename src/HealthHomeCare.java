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
                    [1] Inserir paciente
                    [2] Percorrer fila Monitoramento
                    [3] Percorrer fila Atenção
                    [4] Retirar paciente da fila
                    [5] Encerrar programa
                    """);
            opcao = e.nextInt();

            switch (opcao){
                case 1:
                    inserirPaciente();
                    break;
                case 2:
                    percorrerMonitora();
                    break;
                case 3:
                    percorrerAtencao();
                    break;
                case 4:
                    retirarPaciente();
                    break;
                case 5:
                    finalizar();
                    break;
                default:
                    System.out.println("Escolha uma opção válida (1), (2), (3), (4) e (5): ");
                    break;
            }

            System.out.println();

            }

    }

    private static void inserirPaciente() {
        int id;

        System.out.println("Digite o ID do paciente: ");
        id=e.nextInt();

        filaMonitora.enqueue(new Paciente(id));

        System.out.println();
        System.out.println("----PACIENTE " + id + " FOI INSERIDO-----");

    }

    private static void percorrerMonitora() {
        boolean pacienteNormal;

        int qtd = filaMonitora.qtdPaciente;

        for (int i = 0; i < qtd; i++) {

            Paciente paciente = filaMonitora.dequeue();

            System.out.println("Paciente " + paciente.getId());

            pacienteNormal = medir(paciente);

            if (pacienteNormal){
                paciente.setQtdVezes(0);
                filaMonitora.enqueue(paciente);
            }else {

                if (paciente.getQtdVezes() == 0){
                    paciente.setQtdVezes(1);
                    filaMonitora.enqueue(paciente);
                }else{
                    filaAtencao.enqueue(paciente);
                }
            }

            System.out.println("-------------------------");

        }


    }

    private static void percorrerAtencao() {
        boolean pacienteNormal;

        int qtd = filaAtencao.qtdPaciente;
        int opcao;

        for (int i = 0; i < qtd; i++) {

            Paciente paciente = filaAtencao.dequeue();

            System.out.println("Paciente " + paciente.getId());

            pacienteNormal = medir(paciente);

            if (paciente.getQtdVezes() == 1){
                filaAtencao.enqueue(paciente);
                if (pacienteNormal){
                    paciente.setQtdVezes(0);
                }else {
                    paciente.setQtdVezes(2);
                }
            }else {
                if (pacienteNormal){
                    filaMonitora.enqueue(paciente);
                    System.out.println("Paciente " + paciente.getId() + "voltou para fila Monitora!");
                }else {
                    System.out.println("Paciente " + paciente.getId() + " foi para a teleconsulta!");
                    System.out.println("""
                            Medidas do paciente:
                            Diastole: %d
                            Sistole: %d
                            Frenquência Cardíaca: %d
                            """.formatted(paciente.getDiastole(), paciente.getSistole(), paciente.getFrequenciaCardiaca()));
                    System.out.println("O paciente deve voltar para fila Monitoramento(1) ou deve ir ao médico(2)? ");
                    opcao = e.nextInt();

                    if (opcao == 1){
                        filaMonitora.enqueue(paciente);
                        System.out.println("Paciente voltou para a fila monitoramento!");
                    }else {
                        System.out.println("O paciente " + paciente.getId() + " foi para o Hospital");
                    }

                }
            }
        }
    }

    private static void retirarPaciente() {

        int qtd = filaMonitora.qtdPaciente;
        int id;

        System.out.println("Digite o ID do paciente que vai ser retirado: ");
        id = e.nextInt();

        for (int i = 0; i < qtd; i++) {

            Paciente paciente = filaMonitora.dequeue();

            if (id == paciente.getId()){
                System.out.println("Paciente " + id + " foi retirado da fila!");
                return;
            }

            filaMonitora.enqueue(paciente);

            if (i == (qtd - 1)){
                System.out.println("Paciente não encontrado!");
            }
        }
    }

    private static void finalizar() {

        int qtdMonitora = filaMonitora.qtdPaciente;
        int qtdAtencao = filaAtencao.qtdPaciente;

        for (int i = 0; i < qtdMonitora; i++) {

            Paciente paciente = filaMonitora.dequeue();

            System.out.println("Pacientes que foram retirados da fila monitoramento --->");
            System.out.println(paciente.getId());
        }

        for (int i = 0; i < qtdAtencao; i++) {

            Paciente paciente = filaAtencao.dequeue();

            System.out.println("Pacientes que foram retirados da fila atenção --->");
            System.out.println(paciente.getId());

        }
    }

    private static boolean medir(Paciente paciente){
        boolean pacienteNormal;
        int diastole;
        int sistole;
        int fCardiaca;

        System.out.println("Digite a mediação de sua Diastole: ");
        diastole=e.nextInt();

        System.out.println("Digite a mediação de sua Sistole: ");
        sistole = e.nextInt();

        System.out.println("Digite a sua frequência Cardíaca: ");
        fCardiaca = e.nextInt();

        paciente.setDiastole(diastole);
        paciente.setSistole(sistole);
        paciente.setFrequenciaCardiaca(fCardiaca);

        if (diastole > 10 || sistole > 14 || fCardiaca > 100 || fCardiaca < 60){
            pacienteNormal = false;
        }else {
            pacienteNormal = true;
        }
        return pacienteNormal;


    }
}
