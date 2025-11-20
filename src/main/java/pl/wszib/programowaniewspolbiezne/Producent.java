package pl.wszib.programowaniewspolbiezne;

class Producent extends Thread {
  private final Bufor _buf;
  private final int _amount;

  public Producent(Bufor buf, int amount) {
    this._buf = buf;
    this._amount = amount;
  }

  @Override
  public void run() {
    for (int i = 0; i < this.getAmount(); ++i) {
      _buf.put(i);
    }
  }

  public int getAmount() {
    return _amount;
  }
}
