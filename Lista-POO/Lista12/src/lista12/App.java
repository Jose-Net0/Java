package lista12;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base: ");
        int base = sc.nextInt();

        System.out.print("Digite o expoente: ");
        int expoente = sc.nextInt();

        Potencia p = new Potencia(base, expoente);
        System.out.println("Resultado: " + p.calcular());

        sc.close();
    }
}
