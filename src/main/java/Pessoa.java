public class Pessoa extends PessoaBase implements CalculadoraIMC {

    private double peso;
    private double altura;
    private boolean ativo;

    public Pessoa(String nome, int idade, double peso, double altura) {
        super(nome, idade);
        this.setPeso(peso);
        this.setAltura(altura);
        this.ativo = true;
    }

    public double getPeso()   { return peso; }
    public double getAltura() { return altura; }
    public boolean isAtivo()  { return ativo; }

    public void setPeso(double peso) {
        if (peso <= 0) throw new EntradaInvalidaException("Peso deve ser positivo!");
        this.peso = peso;
    }

    public void setAltura(double altura) {
        if (altura <= 0) throw new EntradaInvalidaException("Altura deve ser positiva!");
        this.altura = altura;
    }

    @Override
    public double calcularIMC(double peso, double altura) {
        return peso / CalculadoraRecursiva.potencia(altura, 2);
    }

    @Override
    public String classificarIMC(double imc) {
        if (imc < 18.5)      return "Abaixo do peso";
        else if (imc < 25.0) return "Peso normal";
        else if (imc < 30.0) return "Sobrepeso";
        else if (imc < 35.0) return "Obesidade grau I";
        else if (imc < 40.0) return "Obesidade grau II";
        else                 return "Obesidade grau III";
    }

    @Override
    public String exibirPerfil() {
        return "Nome: " + nome +
               " | Idade: " + idade + " anos" +
               " | Peso: " + peso + " kg" +
               " | Altura: " + altura + " m";
    }
}
