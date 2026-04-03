class ShoeExecute{
	public static void main(String[] mob){
		String brand = Shoe.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Shoe.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Shoe.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}