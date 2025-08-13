class Producttotal {

    public static void main(String[] args) {
        double totalPrice = calculateTotalPrice(110000, 10, 18); // price, quantity, gst

        System.out.println("Product: iPhone 16 Pro");
        System.out.println("Total Price (with GST) for 10 quantity: ₹" + totalPrice);
    }

    public static double calculateTotalPrice(int productPrice, int productQuantity, double gstRate) {
        double gstAmount = (productPrice * gstRate) / 100;
        double priceWithGst = productPrice + gstAmount;
        return priceWithGst * productQuantity;
    }
}
