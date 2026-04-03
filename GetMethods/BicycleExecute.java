class BicycleExecute{
	public static void main(String[] mob){
		String brand = Bicycle.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Bicycle.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Bicycle.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}