package Potencia;

import java.util.Scanner;

public class potencia {
    public static void main (String[] args) {

        int base, exp;
        int res = 1;
        int cont = 1;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe a base: ");
        base = scanner.nextInt();

        val(base, scanner);

        System.out.println("Informe o expoente: ");
        exp = scanner.nextInt();

        val(exp, scanner);

        System.out.println("");

        do {
            res *= base;
            System.out.println(base + " elevado a " + cont + " é igual a: " + res);
            cont++;
            exp--;
//            System.out.println("Resultado parcial:" + res);
        } while (exp>0);

        System.out.println("");
        System.out.println("O resultado final é: " + res);


    }

    public static void val(int x, Scanner scanner){
        do {
            System.out.println("O valor deve ser maior que zero. Digite novamente.");
            x = scanner.nextInt();
        } while (x <= 0);
    }
}
