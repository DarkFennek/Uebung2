package h2;

public class H2_main {
    public static void main(String[] args) {
     
        int i = 5;
        int j = 12;
        int k = 8;
        int min, max;

      
        if (i < j && i < k) {
            min = i;
        } else if (j < i && j < k) {
            min = j;
        } else {
            min = k;
        }

        // Maximum finden
        if (i > j && i > k) {
            max = i;
        } else if (j > i && j > k) {
            max = j;
        } else {
            max = k;
        }

        // Ausgabe
        System.out.println("i = " + i + ", j = " + j + ", k = " + k);
        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
    }
}
