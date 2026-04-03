class PrinterExecute{
	public static void main(String[] mob){
		String brand = Printer.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Printer.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Printer.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}