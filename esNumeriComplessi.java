public class esNumeriComplessi {
    
    public static void main(String[] args){

        System.out.printf("Stampa primo numero: ");
        NumeroComplesso c1 = new NumeroComplesso(60, 25);     
        System.out.println(c1.toString());

        System.out.printf("Stampa secondo numero: ");
        NumeroComplesso c2 = new NumeroComplesso(80, 15);     
        System.out.println(c2.toString());

        NumeroComplesso c3;

        c3 = c2.add(c1);
        System.out.printf("Stampa somma numeri: ");
        System.out.println(c3.toString());
    }
}