package br.edu.fatecpg.aula.model;

public class Estadio {
    public String nome;
    public String endereco;
    public String horarioJogos;
    public int quantidadeJogos;
    public int capacidadeEstadio;

    public void realizarJogo() {
        System.out.println(nome + " está realizando um jogo!");
        quantidadeJogos++;
    }

    public void venderIngressos() {
        System.out.println("Ingressos sendo vendidos para o jogo no " + nome);
    }

    public void exibirInformacoes() {
        System.out.println("Estádio: " + nome + 
                           ", Endereço: " + endereco + 
                           ", Capacidade: " + capacidadeEstadio + 
                           ", Jogos realizados: " + quantidadeJogos);
    }

    public void marcarEvento() {
        System.out.println("Um evento foi marcado no estádio " + nome);
    }
}
