import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digita la tua stringa: ");
        String frase = sc.nextLine();
        System.out.println(frase);

        System.out.print("Digita la dimensione della chiave: ");
        final int DIM = sc.nextInt();

        System.out.print("Digita gli int che compongono la chiave: ");
        ArrayList<Integer> chiavi = new ArrayList<Integer>();

        for(int i = 0; i < DIM; i++)
            chiavi.add(sc.nextInt());

        ArrayList<Lettera> lettere = creaLettere(frase, chiavi);

        ArrayList<Lettera> fraseCriptata = criptatura(lettere, '+');
        System.out.println("\nLa frase criptata è: ");
        for (Lettera l : fraseCriptata)
            System.out.print(l.stampaC());

        ArrayList<Lettera> fraseDecriptata = criptatura(fraseCriptata, '-');
        System.out.println("\nLa frase decriptata è: ");
        for (Lettera l : fraseDecriptata)
            System.out.print(l.stampaC());
    }

    public static ArrayList<Lettera> creaLettere(String frase, ArrayList<Integer> chiavi) {
        ArrayList<Lettera> aFrase = new ArrayList<>();
        int iKey = 0;

        for(int i = 0; i < frase.length(); i++){
            aFrase.add(new Lettera(frase.charAt(i), chiavi.get(iKey)));

            iKey = (iKey + 1) % chiavi.size();
        }

        return aFrase;
    }

    public static ArrayList<Lettera> criptatura(ArrayList<Lettera> lettere, char type){
        ArrayList<Lettera> fraseModificata = new ArrayList<>();

        for(Lettera l : lettere) {
            Lettera nuova = new Lettera(l.stampaC(), l.stampaKey());
            nuova.cripta(type);
            fraseModificata.add(nuova);
        }

        return fraseModificata;
    }
}