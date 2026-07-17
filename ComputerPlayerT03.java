
import java.util.Scanner;

public class ComputerPlayerT03 extends PlayerT03 {

  public ComputerPlayerT03(String name, BoardT03 myBoard, BoardT03 enemyBoard) {
    super(name, myBoard, enemyBoard);
  }

  public boolean playTurn(Scanner in) {
    // 親クラスの共通処理を super で利用する
    return super.playTurn(in);
  }

  protected int chooseAttackIndex(Scanner in) {
    // 未攻撃の場所から最初のひとつを選ぶ
    int len = enemyBoard.getLength();
    for (int i = 0; i < len; i++) {
      int adr = i; // 添え字は変数
      if (!enemyBoard.isAlreadyAttacked(adr)) {
        return adr;
      }
    }
    // すべて攻撃済みであれば -1（ふつういかない）
    return -1;
  }
}
