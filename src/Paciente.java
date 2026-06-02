public class Paciente {
    private String id;
    private int sistole;
    private int diastole;
    private int frequenciaCardiaca;
    private int qtdVezes;

    public Paciente(String id) {
        this.id = id;
        this.diastole = 0;
        this.sistole = 0;
        this.frequenciaCardiaca = 0;
        this.qtdVezes = 0;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public int getSistole() {
        return sistole;
    }
    public void setSistole(int sistole) {
        this.sistole = sistole;
    }
    public int getDiastole() {
        return diastole;
    }
    public void setDiastole(int diastole) {
        this.diastole = diastole;
    }
    public int getFrequenciaCardiaca() {
        return frequenciaCardiaca;
    }
    public void setFrequenciaCardiaca(int frequenciaCardiaca) {
        this.frequenciaCardiaca = frequenciaCardiaca;
    }
    public int getQtdVezes() {
        return qtdVezes;
    }
    public void setQtdVezes(int qtdVezes) {
        this.qtdVezes = qtdVezes;
    }
}
