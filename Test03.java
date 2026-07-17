
import java.io.IOException;
import java.util.Scanner;

public class Test03 {
  public static void main(String[] args) {
    // Scanner(System.in) は一度だけ生成します（条件(9)）。
    Scanner in = new Scanner(System.in);
    try {
      if (args.length < 2) {
        System.out.println("エラー：CSV ファイルを 2 つ指定してください（例：java Test03 player.csv cpu.csv）。");
        return;
      }
      String playerCsv = args[0];
      String cpuCsv = args[1];

      SubmarineGameT03 game = new SubmarineGameT03();
      try {
        game.init(playerCsv, cpuCsv);
      } catch (InvalidCSVExceptionT03 e) {
        // 自作例外の try-catch（条件(7)）
        System.out.println("エラー：CSV の内容が不正です。理由：" + e.getMessage());
        return;
      } catch (IOException e) {
        // IOException の try-catch
        System.out.println("エラー：ファイルの読み込みに失敗しました。理由：" + e.getMessage());
        return;
      } catch (NumberFormatException e) {
        // NumberFormatException の try-catch
        System.out.println("エラー：CSV 内の数値が不正です。理由：" + e.getMessage());
        return;
      }

      // ゲーム開始
      game.run(in);
    } finally {
      in.close();
    }
  }
}
