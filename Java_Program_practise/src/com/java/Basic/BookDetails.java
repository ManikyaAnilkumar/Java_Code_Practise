package com.java.Basic;

public class BookDetails {
	
	String title;
	String author;
	int price;
	
	public BookDetails(String title,String author,int price)
	{
		this.title= title;
		this.author = author;
		this.price = price;
	}
	
	void showBookDetails()
	{
		System.out.println(" Title of Book  : " + title);
        System.out.println("Author of Book : " + author);
        System.out.println("Price  : " + price);
	}

	public static void main(String[] args) {
		BookDetails b1 = new BookDetails("Java","Sun Microsystem",545);
		BookDetails b2 = new BookDetails("Java","Sun Microsystem",545);
		b1.showBookDetails();
		b2.showBookDetails();
		
		
		
		

	}

}
