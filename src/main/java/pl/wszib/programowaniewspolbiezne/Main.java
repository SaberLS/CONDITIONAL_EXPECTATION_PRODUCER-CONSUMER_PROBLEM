package pl.wszib.programowaniewspolbiezne;

public class Main {
    public static void main(String[] args) {
        Bufor buf = new Bufor(10);
        Konsument konsument = new Konsument(buf);
        Producent producent = new Producent(buf);

        konsument.start();
        producent.start();
    }
}
