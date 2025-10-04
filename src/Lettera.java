public class Lettera {
    private char c;
    private int key;

    public Lettera(char c, int key) {
        this.c = c;
        this.key = key;
    }

    public void cripta(char type) {
        int ascii = (int) c;

        if (type == '+')
            ascii += key;
        else if (type == '-')
            ascii -= key;

        c = (char) ascii; //aggiorno la lettera stessa
    }

    public char stampaC(){ return c; }

    public int stampaKey(){
        return key;
    }
}
