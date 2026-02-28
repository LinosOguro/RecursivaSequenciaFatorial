package controller;

public class SomatoriaController {

	public SomatoriaController() {
		super();
	}
	
	public double fatorial(int n) {
//		Condição de parada
		if (n <= 1) {
			return 1;
		} else {
//			Chama função recursiva para calcular o fatorial
			return n * fatorial(n - 1);
		}
	}
	
	public double sequencia(int n) {
//		Condição de parada
		if (n == 1) {
			return 1;
		} else {
//			Chama função recursiva para calcular a série
			return sequencia(n - 1) + (1 / fatorial(n));
		}
	}
}
