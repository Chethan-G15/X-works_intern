class SmartWatchExecute{
	public static void main(String[] mob){
		String brand = SmartWatch.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = SmartWatch.getColour();
		System.out.println("The color of the brand is"+color);
		double price = SmartWatch.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}