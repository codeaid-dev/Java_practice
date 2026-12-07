public class StaticInitializer {
    // staticフィールド
    static int number;

    // static初期化ブロック
    static {
        IO.println("staticブロックが実行されました。");
        number = 100;
    }

    public static void main(String[] args) {
        IO.println("mainメソッド開始");
        IO.println("numberの値 = " + number);
    }
}
