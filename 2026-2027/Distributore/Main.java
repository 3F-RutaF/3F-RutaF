


public class Main {

    public static void main(String[] args) {
        
       Prodotto[] prodotti = new Prodotto[5];
       Prodotto p1=new Prodotto("Coca Cola", 1.50f);
       Prodotto p2=new Prodotto("Fanta", 1.50f);
       Prodotto p3=new Prodotto("Croccantelle", 0.90f);
       Prodotto p4=new Prodotto("Patatine", 2.50f);
       Prodotto p5=new Prodotto("Acqua", 0.60f);

         Slot[] slots=new Slot[5];
         slots[0]=new Slot(prodotti[0], 10);
         slots[1]=new Slot(prodotti[1], 10);
         slots[2]=new Slot(prodotti[2], 10);
         slots[3]=new Slot(prodotti[3], 10);
         slots[4]=new Slot(prodotti[4], 10);

         Macchinetta macchinetta=new Macchinetta(slots);

         System.out.println("Benvenuto");
         System.out.println("Ecco i prodotti disponibili:");
         macchinetta.stampaProdotti();

         System.out.println("Inserisci l'indice del prodotto che vuoi acquistare:");
         int indice=0;

         System.out.println("Inserisci il denaro:");
         float denaro=2.00f;
         macchinetta.inserisciDenaro(denaro);
         macchinetta.acquistaProdotto(indice);

         System.out.println("Ecco i prodotti disponibili dopo l'acquisto:");
         macchinetta.stampaProdotti();
         
    }

}