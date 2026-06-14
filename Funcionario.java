public abstract class Funcionario {

    private String nome;
    private String matricula;

    public abstract float calcularSalario();

    public float calculaValeTransporte(float pQtdeVales) {
        final float custoVales = pQtdeVales * 1.55f;
        final float limiteDesconto = calcularSalario() * 0.06f;
        if (custoVales > limiteDesconto) {
            return custoVales;
        } else {
            return limiteDesconto;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
