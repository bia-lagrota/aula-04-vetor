package pctEx01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);

        int[] vetor = new int[5]; 

        for (int i = 0; i < 5; i++) {
            System.out.print("digite um número: ");
            vetor[i] = scanner.nextInt();
           
        }

        System.out.println("valores digitados:");
        for (int i = 0; i < 5; i++) {
            System.out.println(vetor[i]);
        
            	
        }
        
	}
	
}
