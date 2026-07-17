import java.io.IOException;
import java.util.Scanner;

public class SubmarineGameT03 {

  private BoardT03 playerBoard;
  private BoardT03 cpuBoard;

  private HumanPlayerT03 human;
  private ComputerPlayerT03 cpu;

  // 初期化：CSV 読み込みと検証
  public void init(String playerCsvPath, String cpuCsvPath)
      throws InvalidCSVExceptionT03, IOException, NumberFormatException {

    System.out.println("1次元潜水艦ゲーム");

    // CSV 読み込み（throws により外へ委ね、InvalidCSVExceptionT03 の throw/throws を満たします）
    System.out.println("player.csvを読み込んでいます");
    this.playerBoard = BoardT03.fromCSV(playerCsvPath);

    // player のボード長チェック（<= 26）
    int len = this.playerBoard.getLength();
    if (len > 26) {
      throw new InvalidCSVExceptionT03("player のボード長が 26 を超えています（長さ=" + len + "）。");
    }
    if (!this.playerBoard.hasAtLeastOneSubmarine()) {
      throw new InvalidCSVExceptionT03("player の CSV に潜水艦が 1 隻もありません。");
    }

    System.out.println(this.playerBoard.toString()); // toString の利用（条件(5)）

    System.out.println();
    System.out.println("cpu.csvを読み込んでいます");
    this.cpuBoard = BoardT03.fromCSV(cpuCsvPath);

    int cpuLen = this.cpuBoard.getLength();
    if (!this.cpuBoard.hasAtLeastOneSubmarine()) {
      throw new InvalidCSVExceptionT03("cpu の CSV に潜水艦が 1 隻もありません。");
    }
    if (cpuLen != len) {
      throw new InvalidCSVExceptionT03("player と cpu のボード長が一致していません（player=" + len + ", cpu=" + cpuLen + "）。");
    }


    System.out.println(this.cpuBoard.summary(false));

    // プレイヤー生成
    this.human = new HumanPlayerT03("player", this.playerBoard, this.cpuBoard);
    this.cpu = new ComputerPlayerT03("cpu", this.cpuBoard, this.playerBoard);
  }
  // ゲーム本体の進行
  public void run(Scanner in) {
    System.out.println();
    printBoards(); // 初期ボード表示
    gamereport();
    printLegend();
    int turn = 1;

    // 先攻：人間プレイヤー
    while (true) {
      System.out.println("[playerのターン]" + turn);
      this.human.playTurn(in);
      if (!this.cpuBoard.hasRemainingSubmarines()) {
        // player 勝利
        endGameReport("player");
        break;
      }

      System.out.println("[cpuのターン]" + turn);
      this.cpu.playTurn(in);
      printBoards();
      gamereport();
      if (!this.playerBoard.hasRemainingSubmarines()) {
        // cpu 勝利
        endGameReport("cpu");
        break;
      }
      turn++;
    }
  }

  private void printBoards() {
    System.out.println();
    System.out.println("--- " + BoardT03.labelsLine(this.playerBoard.getLength()));
    String playerLine = this.playerBoard.displayLine('p', true); // player は潜水艦が見える
    String cpuLine = this.cpuBoard.displayLine('c', false); // cpu は開始直後は不可視
    System.out.println(playerLine);
    System.out.println(cpuLine);
  }

  private void printLegend() {
    System.out.println("[記号]~=海,数字=潜水艦,x=命中,o=外れ,#=撃沈");
  }

  private void endGameReport(String winner) {
    System.out.println();
    System.out.println("ゲーム終了");
    if ("player".equals(winner)) {
      System.out.println("playerの勝利");
    } else {
      System.out.println("cpuの勝利");
    }
    System.out.println();
    System.out.println("[最終戦績]");
    System.out.println("player");
    System.out.println("撃沈した潜水艦: " + this.cpuBoard.getSunkCount() + "隻");
    System.out.println("残り潜水艦: " + this.cpuBoard.getRemainingCount() + "隻");

    System.out.println("cpu");
    System.out.println("撃沈した潜水艦: " + this.playerBoard.getSunkCount() + "隻");
    System.out.println("残り潜水艦: " + this.playerBoard.getRemainingCount() + "隻");

    System.out.println();
    System.out.println("[最後のボード]");
    printBoards();
  }

  public void gamereport() {
    int pSunk = this.playerBoard.getSunkCount();
    int pRem = this.playerBoard.getRemainingCount();
    int cSunk = this.cpuBoard.getSunkCount();
    int cRem = this.cpuBoard.getRemainingCount();
    System.out.println("[player]撃沈" + pSunk + "残" + pRem + "[cpu]撃沈" + cSunk + "残" + cRem);
  }
}
