package view;

import java.util.Scanner;

import controller.SomatoriaController;

public class Somatoria {

	public static void main(String[] args) {
		SomatoriaController sc = new SomatoriaController();
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Insira um número: ");
		int n = ler.nextInt();
		
		double resultado = sc.sequencia(n);
		System.out.println("O somatória da sequencia é: " + resultado);
		
		ler.close();
	}
}
