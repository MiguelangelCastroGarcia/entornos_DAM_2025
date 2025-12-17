package practica01;

import java.util.Scanner;

public class Main {
	
	public static int genRandom(int num1, int num2) {
		return (int)(Math.floor(Math.random()*(num2-num1+1)+num1));
	}
	
	public static boolean isEven(int num) {
		if (num % 2 == 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public static void insertValue(int[] array, int num1, int num2, String oddEven) {
		int randNum=0;
		for (int i=0; i < array.length; i++) {
			if (oddEven == "odd") {
				do {
					randNum = genRandom(num1, num2);
				} while (isEven(randNum) == true);
				array[i] = randNum;
			} else {
				do {
					randNum = genRandom(num1, num2);
				} while (isEven(randNum) == false);
				array[i] = randNum;
			}
		}
	}
	
	public static void showValue(int[] array) {
		for (int i=0; i < array.length; i++) {
			System.out.print("["+i+"] = " + array[i] + " ");	
		}
		System.out.println();
	}
	
	public static int highestNum(int[] array) {
		int max=0;
		for (int i=0; i < array.length; i++) {
			if (array[i] > max) {
				max = array[i];
			}
		}
		return max;
	}

	public static int lowestNum(int[] array) {
		int min=0;
		min = array[0];
		for (int i=0; i < array.length; i++) {
			if (array[i] < min) {
				min = array[i];
			}
		}
		return min;
	}
	
	public static int maxCommonDivisor(int num1, int num2) {
        int tmp;
        while (num2 != 0) {
            tmp = num2;
            num2 = num1 % num2;
            num1 = tmp;
        }
        return num1;
    }
	
	public static void main(String[] args) {
		int[] arrayOdd;
		int[] arrayEven;
		Scanner input = new Scanner(System.in);
		
		System.out.print("Por favor, introduce el tamaño del array de impares: ");
		arrayOdd = new int[input.nextInt()];
		System.out.println("\nTamaño del ARRAY IMPARES: " + arrayOdd.length);
		System.out.println("ARRAY DE IMPARES: ");
		insertValue(arrayOdd, 5, 50, "odd");
		showValue(arrayOdd);
		arrayEven = new int[lowestNum(arrayOdd)];
		System.out.println("Tamaño del ARRAY PARES: " + arrayEven.length);
		System.out.println("ARRAY DE PARES: ");
		insertValue(arrayEven, 1, arrayEven.length, "even");
		showValue(arrayEven);
		System.out.println("Máximo común divisor de " + lowestNum(arrayEven) + " y " + highestNum(arrayEven) + " es: " + maxCommonDivisor(lowestNum(arrayEven), highestNum(arrayEven)));
		
		input.close();
		System.out.println("\nGoodbye, JoJo!");
	}
}
