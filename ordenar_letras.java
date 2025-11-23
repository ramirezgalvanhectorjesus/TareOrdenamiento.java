import java.util.Scanner;

public class ordenar_letras {

    public static void main(String a[]) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n");
        System.out.println("=============================");
        System.out.println("Cuantas letras quieres meter?");
        System.out.println("=============================");
        int tamano = scanner.nextInt();

        char arrletras[] = new char[tamano];

        int i;
        for (i = 0; i < tamano; i++) {
            System.out.println("Letra " + (i + 1) + ":");
            arrletras[i] = scanner.next().charAt(0);
        }

        char aux;

        for (i=0; i<arrletras.length; i++)
        {
            for (int y=i+1; y< arrletras.length; y++)
            {
                if (arrletras[y]<arrletras[i]) {
                    aux= arrletras[i];
                    arrletras[i]= arrletras[y];
                    arrletras[y]=aux;

                }
            }
        }
        for (i=0; i<arrletras.length; i++){
            System.out.print(arrletras[i]);
        }
        System.out.println();
    }
}