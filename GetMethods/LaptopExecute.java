class LaptopExecute{
	public static void main(String[] lap){
		String brand = Laptop.getBrand();
		System.out.println("The brand is"+brand);
		double price = Laptop.getPrice();
		System.out.println("The price of brand is"+price);
		String color = Laptop.getColour();
		System.out.println("The color of the brand is "+color);
	}
}