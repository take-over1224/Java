import java.util.ArrayList;

import common.User;

public class Chapter17_02 {
    public static void main(String[] args) {
    	// TODO User型を格納するArraylistを変数名 userList で作成してください。
		ArrayList<User> userList = new ArrayList<User>();

    	/*
    	 *  TODO 以下の情報を持つインスタンスを3つ作成してください
    	 *
    	 *  -------1人目---------
    	 *  名前    ：関哲昭
    	 *  フリガナ：セキテツアキ
    	 *  電話番号：090-0090-3113
    	 *  生年月日：1974/03/21
    	 *  所在地  ：東京都
    	 *
    	 *  -------2人目---------
    	 *  名前    ：菅野玲
    	 *  フリガナ：カンノレイ
    	 *  電話番号：070-3095-3441
    	 *  生年月日：1987/01/20
    	 *  所在地  ：千葉県
    	 *
    	 *  -------3人目---------
    	 *  名前    ：岩本晃義
    	 *  フリガナ：イワモトテルヨシ
    	 *  電話番号：090-5843-8077
    	 *  生年月日：1979/11/25
    	 *  所在地  ：神奈川県
    	 *  
    	 */
		User[] user = new User[3];
		user[0] = new User();
		user[0].setName("関哲昭");
		user[0].setKana("セキテツアキ");
		user[0].setTel("090-0090-3113");
		user[0].setBirthday("1974/03/21");
		user[0].setBloodType("東京都");

		user[1] = new User();
		user[1].setName("菅野玲");
		user[1].setKana("カンノレイ");
		user[1].setTel("070-3095-3441");
		user[1].setBirthday("1987/01/20");
		user[1].setBloodType("千葉県");

		user[2] = new User();
		user[2].setName("岩本晃義");
		user[2].setKana("イワモトテルヨシ");
		user[2].setTel("090-5843-8077");
		user[2].setBirthday("1979/11/25");
		user[2].setBloodType("神奈川県");


    	// TODO 作成したインスタンスを全てuserListに追加してください
		for (int i = 0; i < user.length; i++) {
			userList.add(user[i]);
		}

    	/*
    	 *  TODO userListの情報を全て出力してください。(拡張for文を使用する事)
    	 *
    	 * ※ 以下のように表示されれば正解
    	 * 関哲昭,セキテツアキ,090-0090-3113,1974/03/21,東京都
		 * 菅野玲,カンノレイ,070-3095-3441,1987/01/20,千葉県
		 * 岩本晃義,イワモトテルヨシ,090-5843-8077,1979/11/25,神奈川県
    	 */
		for (User users : userList) {
			System.out.println(users.getName() + users.getKana() + users.getTel() + users.getBirthday() + users.getBloodType());
		}
    }
}