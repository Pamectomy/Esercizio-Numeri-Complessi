public class NumeroComplesso {

    private int parteReale;
    private int  parteImmaginaria;

    // Metodo costruttore
    public NumeroComplesso(int parteReale, int parteImmaginaria){
        this.parteReale = parteReale;
        this.parteImmaginaria = parteImmaginaria;
    }

    // Metodi getter
    public int getParteReale() {
        return parteReale;
    }
    public int getParteImmaginaria() {
        return parteImmaginaria;
    }

    // Metodi setter
    public void setParteReale(int parteReale) {
        this.parteReale = parteReale;
    }
    public void setParteImmaginaria(int parteImmaginaria) {
        this.parteImmaginaria = parteImmaginaria;
    }

    public NumeroComplesso add(NumeroComplesso numeroComplesso){

        NumeroComplesso risultato = new NumeroComplesso(parteReale, parteImmaginaria);

        risultato.parteReale += numeroComplesso.parteReale;
        risultato.parteImmaginaria += numeroComplesso.parteImmaginaria;
        return risultato;
    }

    // Metodo toString
    @Override
    public String toString(){
        return parteReale + " + " + parteImmaginaria + "i";
    }
}