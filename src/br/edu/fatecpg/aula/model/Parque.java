package br.edu.fatecpg.aula.model;

public class Parque {
    public String nome;
    public String endereco;
    public String horarioFuncionamento;
    public double precoEntrada;
    public int quantidadeAtracoes;

    public void abrir() {
        System.out.println(nome + " está aberto!");
    }

    public void fechar() {
        System.out.println(nome + " está fechado!");
    }

    public void receberVisitantes() {
        System.out.println("Visitantes estão entrando no " + nome);
    }

    public void exibirInformacoes() {
        System.out.println("Parque: " + nome + 
                           ", Endereço: " + endereco + 
                           ", Atrações: " + quantidadeAtracoes + 
                           ", Entrada: R$" + precoEntrada);
    }
}
