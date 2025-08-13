class FindProducts
{
  public static void main(String args[])
  {
   String expectedProduct = args[0];
  String products[] = {"MOtorolo" , "Iphone","Samsung","Watch","TV","Fridge"};
   boolean status = FindProducts.searchProduct(products, expectedProduct);
   System.out.println("Is this product available "+status);
  }
  
  private static boolean searchProduct( String products[], String expectedProduct)
  {
    System.out.println("FInding product .... "+expectedProduct);
	boolean isProductAvailabe =false;
	
	for(int i=0; i<products.length;i++)
	{
	 String currentProduct = products[i];
	 
	 if(currentProduct.equals(expectedProduct));
	 {
	 isProductAvailabe=true;
	 }
	}
	return isProductAvailabe;
  }
}