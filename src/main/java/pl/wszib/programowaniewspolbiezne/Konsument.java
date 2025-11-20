package pl.wszib.programowaniewspolbiezne;

class Konsument extends Thread {
  private final Bufor _buf;

  public Konsument(Bufor buf) {
    this._buf = buf;
  }

  @Override
  public void run() {
    for (int i = 0; i < 100; ++i) {
      System.out.println(_buf.get());
    }
  }
}
