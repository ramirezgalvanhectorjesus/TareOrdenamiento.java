import java.util.Scanner;

public class ordenar_numeros{

public static void main (String a []) {


        Scanner scanner = new Scanner(System.in);
	System.out.println("\n");
	System.out.println("==============================");
        System.out.println("cuantos numeros quieres meter?");
	System.out.println("==============================");
        int tamano = scanner.nextInt();

        int arrnumeros[] = new int [tamano];

        int i;
        for (i=0; i< tamano; i++){
            System.out.println("numero " +  (i+1) + ":");
            arrnumeros[i] = scanner.nextInt();
        }

        int aux=0;

        for (i=0; i<arrnumeros.length; i++)
        {
            for (int y=i+1; y< arrnumeros.length; y++)
            {
                if (arrnumeros[y]<arrnumeros[i]){
                    aux= arrnumeros[i];
                    arrnumeros[i]= arrnumeros[y];
                    arrnumeros[y]=aux;
                }
            }
        }
        for (i=0; i<arrnumeros.length; i++){
            System.out.print(arrnumeros[i]);
        }
        System.out.println();
    }
}

