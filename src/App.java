public class App {
    public static int[] crearArry(int[] num) {
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 101);
        }
        return num;
    }

    public static void pintarArray(int[] arry) {
        for (int i = 0; i < arry.length; i++) {
            System.out.printf("| %3d ", i);
        }
        System.out.println();
        for (int i = 0; i < arry.length; i++) {
            System.out.printf("------");
        }
        System.out.println();
        for (int i = 0; i < arry.length; i++) {
            System.out.printf("| %3d ", arry[i]);
        }
    }

    public static int numPrimo(int[] arry) {
        int nPrimo = 0;
        for (int i = 0; i < arry.length; i++) {
            if (esPrimo(arry[i])) {
                nPrimo++;
            }
        }
        return nPrimo;
    }

    public static boolean esPrimo(int num) {
        boolean primo = true;
        if (num < 2) {
            primo = false;
        }
        for (int i = 2; i < num / 2 && primo; i++) {
            if (num % i == 0) {
                primo = false;
            }
        }
        return primo;
    }

    public static void main(String[] args) throws Exception {
        int[] num = new int[10];
        crearArry(num);

        System.out.println("Array original");
        pintarArray(num);

        System.err.printf("%n%n");

        int cantidadPrimo = numPrimo(num);
        int[] primo = new int[cantidadPrimo];
        int nPrimo = 0;

        int cantidadNoPrimo = num.length - cantidadPrimo;
        int[] noPrimo = new int[cantidadNoPrimo];
        int nNoPrimo = 0;

        for (int i = 0; i < num.length; i++) {
            if (esPrimo(num[i])) {
                primo[nPrimo] = num[i];
                nPrimo++;
            } else {
                noPrimo[nNoPrimo] = num[i];
                nNoPrimo++;
            }
        }

        for (int i = 0; i < nPrimo; i++) {
            num[i] = primo[i];
        }
        int j = 0;
        for (int i = nPrimo; i < num.length; i++) {
            num[i] = noPrimo[j];
            j++;
        }
        System.out.println("Array primos delante");
        pintarArray(num);

    }

}
