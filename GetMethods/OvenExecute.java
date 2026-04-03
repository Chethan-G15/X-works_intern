class OvenExecute{
	public static void main(String[] mob){
		String brand = Oven.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Oven.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Oven.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}