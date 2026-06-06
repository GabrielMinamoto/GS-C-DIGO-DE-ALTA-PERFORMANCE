public class FilaPacientes {

    public int qtdPaciente;


        private class No {
            Paciente dado;
            No prox;
        }

        private No ini, fim;

        public void init() {
            ini = fim = null;
        }
        public boolean isEmpty() {
            return (ini == null && fim == null);
        }
        public void enqueue(Paciente elem) {
            qtdPaciente++;
            No novo = new No();
            novo.dado = elem;
            novo.prox = null;
            if (isEmpty()) {
                ini = novo;
            } else {
                fim.prox = novo;
            }
            fim = novo;
        }
        public Paciente dequeue(){
            qtdPaciente--;
            Paciente valor = ini.dado;
            ini = ini.prox;
            if (ini == null){
                fim = null;
            }
            return valor;
        }
        public Paciente first(){
            return ini.dado;
        }


}
