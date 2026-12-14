import java.util.Scanner;
import java.io.PrintWriter;

public class Chapter16_02 {
	public static void main(String[] args) {
		// コンソールに入力された内容をファイルに出力するという処理を作成します。
		System.out.println("日記をつけます。");
		System.out.println("本日のコメントを入力してください");
		// Scanner sc = new Scanner(System.in);
		// String input = sc.nextLine();

		/*TODO: 調べながら入力された値をファイルに出力してください。
		*      ※ 複数行登録したら改行して、書き込みできるようにしてください。 
		*      出力ファイル名 :diary.txt
		*      出力場所      :任意の場所（どこでもOK）
		*/

		// ユーザーのダウンロードファイルに出力
		System.out.println(System.getProperty("user.home"));
		String path = System.getProperty("user.home") + "\\Downloads\\diary.txt";

		// 書き込み処理
		try(Scanner sc = new Scanner(System.in); PrintWriter pw = new PrintWriter(path)) {
			// UI
			System.out.println("[書き込み終了: 0]");
			// 複数行の書き込み
			while (true) {
				// キーボード入力
				String input = sc.nextLine();

				// 終了判定
				if (input.equals("0")) {
					System.out.println("[書き込みが完了しました]");
					System.out.println("[保存先:" + path + "]");
					return;
				}

				// txt書き込み
				pw.println(input);
			}

		} catch (Exception e) {
			System.out.println("例外が発生しました。プログラムを終了します。");
		}
	}
}
