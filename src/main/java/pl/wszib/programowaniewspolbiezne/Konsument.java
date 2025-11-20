package pl.wszib.programowaniewspolbiezne;

class Konsument extends Thread {
  private final Bufor _buf;
  private final int _amount;

  public Konsument(Bufor buf, int amount) {
    this._buf = buf;
    this._amount = amount;
  }

  @Override
  public void run() {
    for (int i = 0; i < this.getAmount(); ++i) {
      System.out.println(_buf.get());
    }
  }

  public int getAmount() {
    return _amount;
  }
}
