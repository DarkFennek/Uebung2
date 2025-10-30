package p3;

import java.util.Random;

public class P3_main {
	public static void main(String[] args) {
		  Random rand = new Random();

		int i = rand.nextInt(10) + 1;
        int j = rand.nextInt(10) + 1;
        int k = rand.nextInt(10) + 1;

        System.out.println("i = " + i + ", j = " + j + ", k = " + k);

        if (i < j) {
            System.out.println("A");
        }
        if (i < k) {
            System.out.println("B");
        }
        if (j < k) {
            System.out.println("C");
        }
    }
}