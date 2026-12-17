import java.util.Scanner;

public class AnalyseNotes {

    public static double moyenne(double[] notes) {
        double somme = 0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.length;
    }

    public static double max(double[] notes) {
        double max = notes[0];
        for (double n : notes) {
            if (n > max) max = n;
        }
        return max;
    }

    public static double min(double[] notes) {
        double min = notes[0];
        for (double n : notes) {
            if (n < min) min = n;
        }
        return min;
    }

    // Nombre de notes inférieures à la moyenne de l'étudiant
    public static int nbNotesSousLaMoyenne(double[] notes) {
        double moy = moyenne(notes);
        int compteur = 0;
        for (double n : notes) {
            if (n < moy) compteur++;
        }
        return compteur;
    }

    public static String mention(double moy) {
        if (moy >= 16) return "Très bien";
        if (moy >= 14) return "Bien";
        if (moy >= 12) return "Assez bien";
        if (moy >= 10) return "Passable";
        return "Ajourné";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nombre de notes : au moins 1
        int nb;
        do {
            System.out.print("Nombre de notes : ");
            while (!sc.hasNextInt()) {
                sc.next(); // ignore la saisie invalide
                System.out.print("Entrez un entier : ");
            }
            nb = sc.nextInt();
        } while (nb <= 0);

        // Saisie des notes, redemandées si hors de [0 ; 20]
        double[] notes = new double[nb];
        for (int i = 0; i < nb; i++) {
            do {
                System.out.print("Note " + (i + 1) + " : ");
                while (!sc.hasNextDouble()) {
                    sc.next();
                    System.out.print("Entrez un nombre : ");
                }
                notes[i] = sc.nextDouble();
            } while (notes[i] < 0 || notes[i] > 20);
        }

        double moy = moyenne(notes);

        System.out.println("\n----- BILAN -----");
        System.out.printf("Moyenne : %.2f%n", moy);
        System.out.println("Note max : " + max(notes));
        System.out.println("Note min : " + min(notes));
        System.out.println("Notes sous la moyenne : " + nbNotesSousLaMoyenne(notes));
        System.out.println("Mention : " + mention(moy));

        sc.close();
    }
}
