
public class SubmarineT03 {

  private final int id;
  private final int startIndex;
  private final int length;

  private int hitCount;

  public SubmarineT03(int id, int startIndex, int length) {
    this.id = id;
    this.startIndex = startIndex;
    this.length = length;
    this.hitCount = 0;
  }

  public int getId() {
    return this.id;
  }

  public int getStartIndex() {
    return this.startIndex;
  }

  public int getLength() {
    return this.length;
  }

  public void registerHit(int index) {
    // index が自分の範囲か、念のためチェック
    int end = this.startIndex + this.length;
    int adr = index;
    if (adr >= this.startIndex && adr < end) {
      this.hitCount++;
    }
  }

  public boolean isSunk() {
    return this.hitCount >= this.length;
  }
}
