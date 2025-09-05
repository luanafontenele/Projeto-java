package br.edu.fatecpg.aula.model.view;

import br.edu.fatecpg.aula.model.Carro;
import br.edu.fatecpg.aula.model.Estadio;
import br.edu.fatecpg.aula.model.Parque;
import br.edu.fatecpg.aula.model.Praia;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando Classes ===");

        Carro meuCarro = new Carro();
        meuCarro.cor = "Preto";
        meuCarro.modelo = "Logan";
        meuCarro.capacidadeTanque = 40.0;
        System.out.println("Cor do meuCarro: " + meuCarro.cor);
        meuCarro.ligar();

        Carro meuCarroNovo = new Carro();
        meuCarroNovo.capacidadeTanque = 50.0;
        System.out.println("Capacidade do tanque: " + meuCarroNovo.capacidadeTanque);
        meuCarroNovo.ligar();

        Estadio estadio1 = new Estadio();
        estadio1.nome = "Maracanã";
        estadio1.endereco = "Rio de Janeiro";
        estadio1.capacidadeEstadio = 80000;
        estadio1.exibirInformacoes();
        estadio1.realizarJogo();

        Estadio estadio2 = new Estadio();
        estadio2.nome = "Morumbi";
        estadio2.endereco = "São Paulo";
        estadio2.capacidadeEstadio = 67000;
        estadio2.exibirInformacoes();
        estadio2.marcarEvento();

        Parque parque1 = new Parque();
        parque1.nome = "Hopi Hari";
        parque1.endereco = "Vinhedo - SP";
        parque1.quantidadeAtracoes = 15;
        parque1.precoEntrada = 150.0;
        parque1.exibirInformacoes();
        parque1.abrir();

        Parque parque2 = new Parque();
        parque2.nome = "Beto Carrero";
        parque2.endereco = "Santa Catarina";
        parque2.quantidadeAtracoes = 20;
        parque2.precoEntrada = 200.0;
        parque2.exibirInformacoes();
        parque2.receberVisitantes();

       
        Praia praia1 = new Praia();
        praia1.nome = "Copacabana";
        praia1.endereco = "Rio de Janeiro";
        praia1.salvaVidas = true;
        praia1.quantidadeBarracas = 50;
        praia1.numeroVisitantes = 5000;
        praia1.exibirInformacoes();
        praia1.nadar();

        Praia praia2 = new Praia();
        praia2.nome = "Praia do Forte";
        praia2.endereco = "Bahia";
        praia2.salvaVidas = false;
        praia2.quantidadeBarracas = 20;
        praia2.numeroVisitantes = 2000;
        praia2.exibirInformacoes();
        praia2.limparPraia();
    }
}

