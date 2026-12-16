import java.util.ArrayList;

import common.FoodUtill;
import common.Food;

public class Chapter17_04 {
    public static void main(String[] args) {
    	// TODO FoodUtillクラスのgetFoodListメソッドを使用して料理一覧を取得してください
		ArrayList<Food> foodList = FoodUtill.getFoodList();

    	/*
    	 *  TODO 料理一覧の中からランダムに3品選んで、
    	 *  選んだ料理名3つと合計の値段を出力してください。
    	 *  ※ 同じ料理が2回以上表示されてはいけません 
    	 *  例）
    	 *  焼きそば
    	 *  カレー
    	 *  ナポリタン
    	 *  合計金額は1650円です
    	 */
    	int random;
		Food[] foods = new Food[3];
		boolean isDuplicate = false;

		if (foodList == null || foodList.size() < 3) { return; }

		for (int i = 0; i < foods.length; i++) {
			do {
				isDuplicate = false;

				// ランダム数値
				random = (int)(Math.random() * foodList.size());
				
				// リストから取得
				Food tempFood = foodList.get(random);

				// 重複判定
				for (Food food : foods) {
					if (tempFood == food) {// 重複した場合
						isDuplicate = true;
						break;
					}
				}

				// 重複していない場合
				if (!isDuplicate) { 
					foods[i] = tempFood;
					break; 
				}

			} while(true);
		}

		// 出力処理
		int total = 0;
		for (int i = 0; i < foods.length; i++) {
			System.out.println(foods[i].getName());
			total += foods[i].getPrice();
		}

		// 合計金額
		System.out.println("合計金額は" + total + "円です");
    }
}