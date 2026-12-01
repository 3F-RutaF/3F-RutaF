
class Veicolo {

    public void descrizione() {
        System.out.println("Sono un veicolo");
    }
}

class Automobile extends Veicolo {

    @Override
    public void descrizione() {
        System.out.println("Sono un'automobile");
    }
}

public class Main {
    public static void main(String[] args) {

        Automobile auto = new Automobile();

        // Override
        auto.descrizione();

        // Try-catch
        try {
            int velocita = 100;
            int risultato = velocita / 0;
            System.out.println(risultato);
        }
        catch (ArithmeticException e) {
            System.out.println("Errore: non puoi dividere per zero!");
        }
    }
}
