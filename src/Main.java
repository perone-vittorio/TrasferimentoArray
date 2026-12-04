//Dato un array di numeri casuali da 1 a 100, e creare un secondo array con i multipli dati da un numero in input;
import java.util.Scanner;
import java.util.Random;
class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        int numero, dimensione,m,sel=0;
        do {
            System.out.println("Inserisci un valore per definire la dimensione dell array che sia maggiore di 0:");
            dimensione = t.nextInt();
        } while (dimensione <= 0);
        System.out.println("Dammi un numero e ti dirò quanti suoi multipli che  sono presenti nell array:");
        numero=t.nextInt();
        System.out.println("Inserisci 1 per vedere i multipli,seleziona un numero diverso da 1 per uscire");
        

                int[]array=new int[dimensione];
                int[] mult=new int [dimensione];
                caricaArray(array);
                stampaArray(array,dimensione);
                System.out.println("\nI multipli compresi a:"+numero+" è:");
                arrayOrdinato(mult);


    }
    public static void caricaArray(int []array){
        Random r=new Random();
        for(int i=0;i<array.length;i++){
            array[i]=r.nextInt(100)+1;
        }
    }

    public static void stampaArray(int[] array,int dimensione){
        for(int i=0;i<dimensione;i++){
            System.out.print(array[i]+" ");
        }
    }

    public static int multipli(int[]array,int numero,int[]mult){
        int j=0;
        for(int i=0;i<array.length;i++){
            if(array[i]%numero==0){
                mult[j]=array[i];
                j++;
            }

        }
        return j;

    }
    public static void arrayOrdinato(int[] mult){
        for(int i=0;i<mult.length;i++){
            System.out.print(mult[i]+" ");
        }
    }



}