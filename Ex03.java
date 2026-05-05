package pctEx03;

import java .util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] vetor = {10, 25, 8, 40, 3, 30};

        int maior = vetor[0];

        for (int i = 1; i < 6; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }

        System.out.println("maior valor: " + maior);

	}

}
