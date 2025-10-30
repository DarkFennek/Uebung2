package h3;

public class H3_main {
	public static void main(String[] args) {

		int i = 140;
		int j = 150;
		int k = -10;

		boolean expr1 = i > j;
		boolean expr2 = i > 200;
		boolean expr3 = j > 100;

		if (expr1 && !expr2 && !expr3) {
			k = 1;
		} else if (expr1 && expr2 && !expr3) {
			k = 2;
		} else if (expr1 && expr2 && expr3) {
			k = 3;
		} else if (!expr1 && !expr2 && !expr3) {
			k = 4;
		}

		System.out.println("Vorraussetzung i>j = " + expr1);
		System.out.println("Vorraussetzung i>200 = " + expr2);
		System.out.println("Vorraussetzung j>100 = " + expr3);
		System.out.println("i = " + i + ", j = " + j + ", k = " + k);
		
	}
}
