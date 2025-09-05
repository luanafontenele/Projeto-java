package br.edu.fatecpg.aula.model;

public class Praia {
    public String nome;
    public String endereco;
    public boolean salvaVidas;
    public int quantidadeBarracas;
    public int numeroVisitantes;

    public void nadar() {
        System.out.println("Os visitantes estão nadando na praia " + nome);
    }

    public void praticarEsporte() {
        System.out.println("As pessoas estão praticando esportes na praia " + nome);
    }

    public void exibirInformacoes() {
        System.out.println("Praia: " + nome + 
                           ", Endereço: " + endereco + 
                           ", Salva-vidas: " + (salvaVidas ? "Sim" : "Não") + 
                           ", Barracas: " + quantidadeBarracas + 
                           ", Visitantes: " + numeroVisitantes);
    }

    public void limparPraia() {
        System.out.println("A praia " + nome + " está sendo limpa!");
    }
}
