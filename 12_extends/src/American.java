public class American extends Human implements Runner {
	
	// 国籍
	@Override 
	public void nationality() {
		System.out.println("国籍：アメリカ人");
	}

	// 走る
	public void run() {
		System.out.println("アメリカ人が走る");
	}
}
