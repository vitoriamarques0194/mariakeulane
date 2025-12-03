import java.util.Scanner;
import java.text.DecimalFormat;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");

        double[] notas = new double[8];

        System.out.println("========================================");
        System.out.println("        SISTEMA DE CÁLCULO DE NOTAS      ");
        System.out.println("========================================\n");

        // Entrada das notas
        for (int i = 0; i < notas.length; i++) {

            while (true) {
                System.out.print("Digite a nota " + (i + 1) + " (0 a 10): ");

                double temp = sc.nextDouble();

                if (temp >= 0 && temp <= 10) {
                    notas[i] = temp;
                    break;
                } else {
                    System.out.println("⚠ Nota inválida! Digite um valor entre 0 e 10.\n");
                }
            }
        }

        // Médias bimestrais
        double bim1 = (notas[0] + notas[1]) / 2;
        double bim2 = (notas[2] + notas[3]) / 2;
        double bim3 = (notas[4] + notas[5]) / 2;
        double bim4 = (notas[6] + notas[7]) / 2;

        // Médias semestrais
        double semestre1 = (bim1 + bim2) / 2;
        double semestre2 = (bim3 + bim4) / 2;

        // Média final
        double mediaFinal = (semestre1 + semestre2) / 2;

        // Saída
        System.out.println("\n========================================");
        System.out.println("               RESULTADOS               ");
        System.out.println("========================================");

        System.out.println("1º Bimestre:  " + df.format(bim1));
        System.out.println("2º Bimestre:  " + df.format(bim2));
        System.out.println("1º Semestre:  " + df.format(semestre1));
        System.out.println("----------------------------------------");
        System.out.println("3º Bimestre:  " + df.format(bim3));
        System.out.println("4º Bimestre:  " + df.format(bim4));
        System.out.println("2º Semestre:  " + df.format(semestre2));
        System.out.println("----------------------------------------");
        System.out.println("MÉDIA FINAL:  " + df.format(mediaFinal));
        System.out.println("========================================");

        sc.close();
    }
}