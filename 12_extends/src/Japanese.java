public class Japanese extends Human implements Runner {
	
	// 国籍
	@Override 
	public void nationality() {
		System.out.println("国籍：日本人");
	}

	// 走る
	public void run() {
		System.out.println("日本人が走る");
	}
}
