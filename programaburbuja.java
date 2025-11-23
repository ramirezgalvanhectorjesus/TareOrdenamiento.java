import java.util.Scanner;

public class programaburbuja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        menu(scanner);
    }

    public static void menu(Scanner sc)
    {
	int opcion; 
      
        do {
            System.out.println("====================");
            System.out.println("        MENU");
            System.out.println("1. Ordenar numeros");
            System.out.println("2. Ordenar letras");
            System.out.println("3. Salir");
            System.out.println("====================");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                    ordenar_numeros(sc);
                    break;
                case 2:
                    ordenar_letras(sc);
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 3);
    }


    public static void ordenar_letras(Scanner sc) {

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

	regresar_menu(sc);
    }


public static void ordenar_numeros(Scanner sc) {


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

	regresar_menu(sc);
    }

    public static void regresar_menu(Scanner sc) {
        System.out.print("\n¿Quieres regresar al menu? (s/n): ");
        char r = sc.next().toLowerCase().charAt(0);

        if (r == 's') {
            menu(sc);
        } else {
            System.out.println("Programa finalizado.");
            System.exit(0);
        }
    }

}

