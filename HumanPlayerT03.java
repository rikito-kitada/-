
import java.util.Scanner;

public class HumanPlayerT03 extends PlayerT03 {

  public HumanPlayerT03(String name, BoardT03 myBoard, BoardT03 enemyBoard) {
    super(name, myBoard, enemyBoard);
  }

  public boolean playTurn(Scanner in) {
    // 親クラスの共通処理を super で利用する
    return super.playTurn(in);
  }

  protected int chooseAttackIndex(Scanner in) {
    String s = in.nextLine().trim();
    if (s.length() != 1)
      return -1;
    char c = Character.toLowerCase(s.charAt(0));
    if (c < 'a')
      return -1;
    int idx = c - 'a';
    int adr = idx;
    return adr;
  }
}
