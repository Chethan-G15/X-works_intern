class CameraExecute{
	public static void main(String[] mob){
		String brand = Camera.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Camera.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Camera.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}