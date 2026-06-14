public class FuncionarioMensalista extends Funcionario {

    private int valorMes;

    @Override
    public float calcularSalario() {
        return valorMes;
    }

    public int getValorMes() {
        return valorMes;
    }

    public void setValorMes(int valorMes) {
        this.valorMes = valorMes;
    }
}
