package CaixaEletronico;

import java.util.Scanner;

public class caixaEletronico {
    public static void main (String[] args) {

        boolean cont = true;

        while (cont) {

            System.out.println("Qual valor deseja sacar?");
            Scanner scanner = new Scanner(System.in);
            int valor = scanner.nextInt();

            if (valor < 2) {
                System.out.println("Valor inválido ou muito pequeno.");
                System.out.println("Digite um valor maior ou igual a 2.");

            } else {
                int cem = 0;
                int cinquenta = 0;
                int vinte = 0;
                int dez = 0;
                int cinco = 0;
                int dois = 0;

                while (valor >= 2) {

                    if (valor >= 100) {
                        valor -= 100;
                        cem++;
                    } else if (valor >= 50) {
                        valor -= 50;
                        cinquenta++;
                    } else if (valor >= 20) {
                        valor -= 20;
                        vinte++;
                    } else if (valor >= 10) {
                        valor -= 10;
                        dez++;
                    } else if (valor >= 5) {
                        valor -= 5;
                        cinco++;
                    } else {
                        valor -= 2;
                        dois++;
                    }

                }

                System.out.println("Você receberá:");
                System.out.println("Notas de cem:" + cem);
                System.out.println("Notas de cinquenta:" + cinquenta);
                System.out.println("Notas de vinte:" + vinte);
                System.out.println("Notas de dez:" + dez);
                System.out.println("Notas de cinco:" + cinco);
                System.out.println("Notas de dois:" + dois);

                if (valor != 0) {
                    System.out.println("E sobrará R$" + valor);
                }
            }

            System.out.println("");
            System.out.println("Deseja calcular mais um troco? Digite 1 para sim e 2 para não.");
            int res = scanner.nextInt();

            if (res == 2) {
                cont = false;
            } else {
                System.out.println("");
            }

        }



        }


}


