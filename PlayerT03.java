
import java.util.ArrayList;
import java.util.Scanner;

public abstract class PlayerT03 {

  protected final String name;
  protected final BoardT03 myBoard;
  protected final BoardT03 enemyBoard;

  protected final ArrayList<Integer> attackHistory;

  public PlayerT03(String name, BoardT03 myBoard, BoardT03 enemyBoard) {
    this.name = name;
    this.myBoard = myBoard;
    this.enemyBoard = enemyBoard;
    this.attackHistory = new ArrayList<>();
  }

  // 1 ターン分の共通処理：抽象メソッドで攻撃先を取得し、攻撃実行・メッセージ出力までを行う
  public boolean playTurn(Scanner in) {
    while (true) {
      int len = enemyBoard.getLength();
      System.out.println("攻撃ラベルを入力してください[a-" + (char) ('a' + len - 1) + "]");
      int idx = chooseAttackIndex(in); // 抽象メソッド
      // 範囲チェック
      if (idx < 0 || idx >= len) {
        System.out.println("無効な攻撃ラベルです。範囲は [a-" + (char) ('a' + len - 1) + "] です。再入力してください。");
        continue;
      }

      char label = (char) ('a' + idx);
      System.out.println(this.name + "が[" + label + "]を攻撃");

      BoardT03.AttackResult result = enemyBoard.attack(idx);
      if (result.already) {
        System.out.println("結果[済]：その場所は既に攻撃済みです。別の場所を選んでください。");
        continue; // 再入力
      } else if (result.sunk) {
        System.out.println("結果[撃沈]");
      } else if (result.hit) {
        System.out.println("結果[命中]");
      } else {
        System.out.println("結果[外れ]");
      }

      this.attackHistory.add(idx);
      break; // ターン終了
    }
    return true;
  }

  // 攻撃先の選択
  protected abstract int chooseAttackIndex(Scanner in);
}
