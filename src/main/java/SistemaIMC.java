public class SistemaIMC {

    private Historico historico = new Historico();

    public void processar(Pessoa pessoa) {
        double imc = pessoa.calcularIMC(pessoa.getPeso(), pessoa.getAltura());
        String classificacao = pessoa.classificarIMC(imc);

        String linha = pessoa.getNome() +
                       " -> IMC: " + String.format("%.2f", imc) +
                       " (" + classificacao + ")";

        historico.adicionar(linha);
        System.out.println("\n  " + linha);
    }

    public void exibirHistorico() {
        historico.exibir();
    }
}
