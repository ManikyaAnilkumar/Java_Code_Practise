package com.javaprogram.Method;

public class Table {

	public void printTable(int n) {
       for(int i =1;i<=10;i++) {
    	   int m = n*i;
    	   System.out.println(n+"*"+i+"="+m);
    	  
       }
       
	}
	public static void main(String[] args) {
		Table t = new Table();
		t.printTable(5);
	}

}
