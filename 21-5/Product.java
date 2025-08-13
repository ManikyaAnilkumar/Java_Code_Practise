 class Product {

    public static void main(String[] args) {
        double totalPrice = totalPrice(110000, 10, 18); 

        System.out.println("Product: iPhone 16 Pro");
        System.out.println("Price of 1 iPhone without GST: 110000");
        System.out.println("Total Price of 10 iphone with GST: " + totalPrice);
    }

    public static double totalPrice(int productPrice, int productQuantity, double gstRate) {
        double gstAmount = (productPrice * gstRate) / 100;      
        double priceWithGst = productPrice + gstAmount;         
        return priceWithGst * productQuantity;
    }
}
