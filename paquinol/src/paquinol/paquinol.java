package paquinol;

import java.util.*;
public class paquinol {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		int numbers [][] = {{120,250,789,7},{58,79,31,87},{8,1,2,3},{99,98,97,96}};
		for (int a = 0; a < numbers.length; a++) {
			for(int b = 0; b < numbers[a].length; b++) {
				System.out.print(numbers[a][b] + ", ");
			}
			System.out.println(" ");
		}
		
		
		for (int a = 0; a < numbers.length; a++) {
			for(int b = 0; b < numbers[a].length; b++) {
				if(numbers[a][b] == 1) {
					numbers [a][b] = 50;
					System.out.println("Number 1 is found at index " + (a) + " and" + (b));
				}
			}
		}
		for (int a = 0; a < numbers.length; a++) {
			for(int b = 0; b < numbers[a].length; b++) {
				System.out.print(numbers[a][b] + ", ");
			}
			System.out.println(" ");
		}
		
		
	}

}
