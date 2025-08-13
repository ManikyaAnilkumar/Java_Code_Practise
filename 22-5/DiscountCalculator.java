class DiscountCalculator
 {

    public static void main(String[] args) 
	{
        int price = 15000;
        calculateDiscount(price);
    }

    public static void calculateDiscount(int price) {
        int finalPrice;

        if (price >= 5000 && price <= 10000) 
		{
            finalPrice = price - (price * 5 / 100);
            System.out.println("Congratulations! You are eligible for a 5% discount.");
            System.out.println("Final amount after discount: " + finalPrice);
        }
		else if (price > 10000 && price <= 20000) 
		{
            finalPrice = price - (price * 3 / 100);
            System.out.println("Congratulations! You are eligible for a 3% discount.");
            System.out.println("Final amount after discount: " + finalPrice);
        }
		else 
		{
            System.out.println("Sorry! You are not eligible for a discount.");
            System.out.println(" Total amount to pay: " + price);
        }
    }
}
