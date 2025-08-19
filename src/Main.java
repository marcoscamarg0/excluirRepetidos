import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[20];
        String[] nomesUnicos = new String[20];
        int contadorUnicos = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = sc.nextLine();
        }

        for (int i = 0; i < 20; i++) {
            boolean repetido = false;
            for (int j = 0; j < contadorUnicos; j++) {
                if (nomes[i].equalsIgnoreCase(nomesUnicos[j])) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido) {
                nomesUnicos[contadorUnicos] = nomes[i];
                contadorUnicos++;
            }
        }

        System.out.println("nomes após exclusão dos repetidos:");
        for (int i = 0; i < contadorUnicos; i++) {
            System.out.println(nomesUnicos[i]);
        }

        sc.close();
    }
}
