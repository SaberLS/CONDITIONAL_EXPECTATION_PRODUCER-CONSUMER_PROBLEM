package pl.wszib.programowaniewspolbiezne;

class Bufor {
  private final int[] _buf; // przechowuje produkty
  private int inBuff = 0, // ilość produktów w buforze
      in = 0, // wskaźnik do miejsca na nowo wyprodukowany element
      out = 0; // wskaźnik do miejsca w którym znajduje się najdawniej wyprodukowany element

  public Bufor(int size) {
    this._buf = new int[size];
  }

  public synchronized void put(int val) {
    // Poczekaj aż w buforze zwolni się miejsce
    while (inBuff == _buf.length) {
      this.sleep();
    }

    System.out.println("Produkuje " + val + " ...");
    // Zapisz nowy produkt do bufora
    _buf[in] = val;

    in = this.nastepnyIndex(this.in);

    // zwiększ licznik elementów zapisanych w buforze
    inBuff++;

    // po wyprodukowaniu wybudź oczekujące wątki
    notifyAll();
  }

  public synchronized int get() {
    // poczekaj jeśli w buforze nie ma nic do odczytu
    while (inBuff == 0) {
      this.sleep();
    }

    // wyjmij z bufora
    int val = _buf[this.out];
    System.out.println("Konsumuje " + val + " ...");

    this.out = this.nastepnyIndex(this.out);

    // zmniejsz iloś aktualnie przechowywanych elementów
    inBuff--;

    // wybudź oczekujące wątki
    notifyAll();

    return val;
  }

  // jeśli wskaźnik jest za daleko wraca do 0
  private int nastepnyIndex(int obecny) {
    return (obecny + 1) % this._buf.length;
  }

  private synchronized void sleep() {
    try {
      wait();
    } catch (InterruptedException e) {
    }
  }
}
