class IronBoxExecute{
	public static void main(String[] mob){
		String brand = IronBox.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = IronBox.getColour();
		System.out.println("The color of the brand is"+color);
		double price = IronBox.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}