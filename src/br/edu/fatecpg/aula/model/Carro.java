package br.edu.fatecpg.aula.model;
 
public class Carro {
 
	
		public String cor;
		public String modelo;
		public double capacidadeTanque;
		public boolean ligado;
 
		
		public void  ligar() {
			if(!ligado) {
				System.out.println("O Carro já está ligado!");
				ligado = true;
		}
			else {
			System.out.println("Carro ligado!");
			}
		}
		
		public void  desligar() {
			if(ligado) {
				System.out.println("Carro Desligado!");
				ligado = false;
			}else {
				System.out.println("Carro já está Desligado!");
			}
		}
		
		public void  acelerar() {
			if(ligado) {
				System.out.println("Carro está acelerado! ");
			}else {
				System.out.println("Carro já está acelerado!");
				this.ligar();
				this.acelerar();
			}
			
			}
			
			
		public void  frear() {
			if(ligado) {
				System.out.println("O Carro freou!");
			}
			
		}
		
		
		
		public void  buzinar() {
			if(ligado) {
				System.out.println("Carro está buzinando!");
			}
			
		}
		
		}
	     
	
 
 
 
 