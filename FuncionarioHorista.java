public class FuncionarioHorista extends Funcionario {

    private int numHorasDia;
    private int numDias;
    private int valorHora;

    @Override
    public float calcularSalario() {
        return numHorasDia * numDias * valorHora;
    }

    public int getNumHorasDia() {
        return numHorasDia;
    }

    public void setNumHorasDia(int numHorasDia) {
        this.numHorasDia = numHorasDia;
    }

    public int getNumDias() {
        return numDias;
    }

    public void setNumDias(int numDias) {
        this.numDias = numDias;
    }

    public int getValorHora() {
        return valorHora;
    }

    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }
}
