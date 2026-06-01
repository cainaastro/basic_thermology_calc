package application;

import java.util.Locale;
import java.util.Scanner;

import util.Conversions;
import util.Measures;


public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Conversions res = new Conversions(); // métodos para não encher o código de coisas que poderiam estar encapsuladas
		System.out.println("Select the type of calc: ");
		System.out.println("[1] Conversions of Temp"); // sim, mesmo sendo o único cálculo, ainda tem o [1], pq pretendo expandir para calorimetria e dilatação térmica dos sólidos!
		System.out.print("type: ");
		int n1 = sc.nextInt();
		
		if (n1 == 1) {
			System.out.println("----------------------------------------------------------"); // questão de design
			System.out.println("Select your temperature measure right now ");
			System.out.println("[1] Celsius");
			System.out.println("[2] Fahrenheit");
			System.out.println("[3] Kelvin");
			int nc1 = sc.nextInt();
			if (nc1 != 1 && nc1 != 2 && nc1 != 3) { // valida se o valor da resposta foi uma das opções
			    do {
			    	System.out.println("Invalid!");
			    	System.out.println();
					System.out.print("Try again:");
					nc1 = sc.nextInt();
				} while (nc1 != 1 && nc1 != 2 && nc1 != 3);
			}
			
			
			System.out.println("----------------------------------------------------------");
			System.out.println("Select the temperature measure you want to");
			System.out.println("[1] Celsius");
			System.out.println("[2] Fahrenheit");
			System.out.println("[3] Kelvin");
			int nc2 = sc.nextInt();
			
			if (nc2 != 1 && nc2 != 2 && nc2 != 3) {
				do {
			    	System.out.println("Invalid!");
			    	System.out.println();
					System.out.print("Try again:");
					nc2 = sc.nextInt();
				} while (nc2 != 1 && nc2 != 2 && nc2 != 3);
			}
			System.out.println("----------------------------------------------------------");
			System.out.println(Measures.getMeasure(nc1) + " to " + Measures.getMeasure(nc2));
			// implantar um metódo para verificar se o que o usuário quer é realmente correto.
			System.out.print(Measures.getMeasure(nc1) + ": " );
			double value = sc.nextDouble();
			System.out.println();
			
			System.out.printf("%.2f %s = %.2f %s", value, Measures.getSign(nc1), res.getResult(value, nc1, nc2), Measures.getSign(nc2)); // printf para que haja apenas 2 casas decimais em qualquer situação
			
		}
		else {
			System.out.println("Invalid");
		}
		
		sc.close();
	}

}
