class MobileExecute{
	public static void main(String[] mob){
		String brand = Mobile.getBrand("Samsung");
		System.out.println("the Brand name is"+brand);
		String color = Mobile.getColour("Blue");
		System.out.println("The color of the brand is"+color);
		double price = Mobile.getPrice(25000);
		System.out.println("The price of the brand is"+price);
	}
}