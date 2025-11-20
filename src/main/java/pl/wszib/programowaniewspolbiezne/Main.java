package pl.wszib.programowaniewspolbiezne;

public class Main {
    public static void main(String[] args) {
        int amount = 100; // ilość do wyprodukowania/skonsumowania
        int buffer_size = 10; // rozmiar bufora

        // utwórz wspólny bufor dla konsumenta i producenta
        Bufor buf = new Bufor(buffer_size);

        Konsument konsument = new Konsument(buf, amount);
        Producent producent = new Producent(buf, amount);

        konsument.start();
        producent.start();
    }
}
