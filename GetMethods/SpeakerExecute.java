class SpeakerExecute{
	public static void main(String[] mob){
		String brand = Speaker.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Speaker.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Speaker.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}