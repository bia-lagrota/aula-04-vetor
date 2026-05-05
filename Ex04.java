package pctEx04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
        int[] vetor = {10, 7, 4, 9, 2, 5, 8, 3};

        int contador = 0;

        for (int i = 0; i < 8; i++) {
            if (vetor[i] % 2 == 0) {
                contador++;
            }
        }

        System.out.println("quantidade de pares: " + contador);
 

	}

}
