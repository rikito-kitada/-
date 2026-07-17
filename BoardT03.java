
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class BoardT03 {

  private final int[] cells; // CSV で読み込んだ元の配置（0=海、>0=潜水艦ID）
  private final char[] marks; // 攻撃結果の表示（'x'=命中, 'o'=外れ, '#'=撃沈）
  private final ArrayList<SubmarineT03> submarines; // 潜水艦一覧

  public BoardT03(int[] cells) throws InvalidCSVExceptionT03 {
    this.cells = cells;
    int n = cells.length;
    this.marks = new char[n];
    for (int i = 0; i < n; i++) {
      this.marks[i] = ' ';
    }
    this.submarines = new ArrayList<>();
    buildSubmarines();
  }

  public static BoardT03 fromCSV(String path)
      throws InvalidCSVExceptionT03, IOException, NumberFormatException {
    // CSV 読み込み（IOException, NumberFormatException の throws）
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
      String line = br.readLine();
      if (line == null) {
        throw new InvalidCSVExceptionT03("CSV が空です。");
      }
      // 2 行目以降があっても不正（仕様では 1 行）
      if (br.readLine() != null) {
        throw new InvalidCSVExceptionT03("CSV が複数行です。1 行にしてください。");
      }

      String[] parts = line.split(",");
      int len = parts.length;
      if (len <= 0) {
        throw new InvalidCSVExceptionT03("CSV の長さが 0 です。");
      }

      int[] cells = new int[len];
      for (int i = 0; i < len; i++) {
        String s = parts[i].trim();
        int value = Integer.parseInt(s); // NumberFormatException の可能性
        cells[i] = value;
      }

      // Board 生成
      return new BoardT03(cells);
    }
  }

  private void buildSubmarines() throws InvalidCSVExceptionT03 {
    // 同一 ID が複数ブロックで現れる場合は不正
    ArrayList<Integer> seenIds = new ArrayList<>();

    int n = this.cells.length;
    int i = 0;
    while (i < n) {
      int adr = i; // 添え字は変数に代入してから使用します
      int id = this.cells[adr];
      if (id <= 0) {
        i++;
        continue;
      }
      // 連続区間の開始
      int start = i;
      int j = i + 1;
      while (j < n) {
        int adr2 = j;
        int idNext = this.cells[adr2];
        if (idNext == id) {
          j++;
        } else {
          break;
        }
      }
      int length = j - start;

      // 既に同じ ID が見つかっていたら不正（離散出現の禁止）
      if (seenIds.contains(id)) {
        throw new InvalidCSVExceptionT03("同じ潜水艦 ID " + id + " が複数の離散区間に現れています。");
      }
      seenIds.add(id);

      // 潜水艦登録
      SubmarineT03 sub = new SubmarineT03(id, start, length);
      this.submarines.add(sub);

      i = j;
    }
  }

  public int getLength() {
    return this.cells.length;
  }

  public boolean hasAtLeastOneSubmarine() {
    return this.submarines.size() > 0;
  }

  public int getSubmarineCount() {
    return this.submarines.size();
  }

  public int getRemainingCount() {
    int count = 0;
    for (SubmarineT03 s : this.submarines) {
      if (!s.isSunk())
        count++;
    }
    return count;
  }

  public int getSunkCount() {
    int count = 0;
    for (SubmarineT03 s : this.submarines) {
      if (s.isSunk())
        count++;
    }
    return count;
  }

  public boolean hasRemainingSubmarines() {
    return getRemainingCount() > 0;
  }

  public boolean isAlreadyAttacked(int index) {
    int adr = index;
    return this.marks[adr] != ' ';
  }

  public static class AttackResult {
    public boolean hit;
    public boolean sunk;
    public boolean already;
    public int submarineId;

    public AttackResult(boolean hit, boolean sunk, boolean already, int submarineId) {
      this.hit = hit;
      this.sunk = sunk;
      this.already = already;
      this.submarineId = submarineId;
    }
  }

  public AttackResult attack(int index) {
    int adr = index;

    if (isAlreadyAttacked(adr)) {
      return new AttackResult(false, false, true, 0);
    }

    int id = this.cells[adr];
    if (id <= 0) {
      // 外れ
      this.marks[adr] = 'o';
      return new AttackResult(false, false, false, 0);
    } else {
      // 命中
      this.marks[adr] = 'x';
      // 対応する潜水艦にヒットを伝える
      SubmarineT03 target = findSubmarineById(id);
      if (target != null) {
        target.registerHit(adr);
        if (target.isSunk()) {
          // 撃沈：潜水艦の範囲を '#' に更新
          int start = target.getStartIndex();
          int len = target.getLength();
          for (int k = 0; k < len; k++) {
            int pos = start + k;
            int adr2 = pos;
            this.marks[adr2] = '#';
          }
          return new AttackResult(true, true, false, id);
        }
      }
      return new AttackResult(true, false, false, id);
    }
  }

  private SubmarineT03 findSubmarineById(int id) {
    for (SubmarineT03 s : this.submarines) {
      if (s.getId() == id)
        return s;
    }
    return null;
  }

  // 表示：ラベル行（a b c ...）
  public static String labelsLine(int length) {
    StringBuilder sb = new StringBuilder();
    sb.append("a");
    for (int i = 1; i < length; i++) {
      int cval = 'a' + i;
      char c = (char) cval;
      sb.append(" ").append(c);
    }
    return sb.toString();
  }

  // 表示：1 行（prefix は 'p' or 'c'）
  public String displayLine(char prefix, boolean revealShips) {
    StringBuilder sb = new StringBuilder();
    sb.append("[").append(prefix).append("] ");
    int n = getLength();
    for (int i = 0; i < n; i++) {
      int adr = i;
      char m = this.marks[adr];
      if (m == ' ') {
        // 未攻撃
        if (revealShips) {
          int id = this.cells[adr];
          if (id > 0) {
            sb.append(id);
          } else {
            sb.append("~");
          }
        } else {
          sb.append("~");
        }
      } else {
        // 攻撃済みの記号（x, o, #）
        sb.append(m);
      }
      if (i != n - 1)
        sb.append(" ");
    }
    return sb.toString();
  }

  public String toString() {
    // 既定（player 用）は「ボード長 + 潜水艦数」を返す
    return summary(true);
  }
  //初期情報（true→ボード長含める。false→含めない）
  public String summary(boolean includeLength) {
    StringBuilder sb = new StringBuilder();
    if (includeLength) {
      sb.append("[ボード長]").append(getLength());
      sb.append("[playerの潜水艦]").append(getSubmarineCount()).append("隻");
    }else {
      sb.append("[cpuの潜水艦]").append(getSubmarineCount()).append("隻");
    }
    return sb.toString();
  }
}
