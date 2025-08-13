class BankAccount
{
  int balance;
  String holderName;
  String branchName;
  String branchcode;
  
  public BankAccount(int _balance,String _holderName)
  {
    balance = _balance;
	holderName = _holderName;
	
  }
  
  public BankAccount(int _balance,String _holderName,String _branchName, String _branchcode)
  {
    balance = _balance;
	holderName = _holderName;
	branchName = _branchName;
	branchcode =_branchcode;
  }
  
  public static void main(String args[])
  {
    BankAccount Account1= new BankAccount(4500,"Manikya");
	BankAccount Account2= new BankAccount(4000,"Rani");
	BankAccount Account3= new BankAccount(4500,"Manikya","Daman","8500958");
	BankAccount Account4= new BankAccount(85500,"Ishika","Vapi","8597550");
	 System.out.println("Holder Name :" +Account1.holderName + " Balance :" +Account1.balance);
    System.out.println("Holder Name :" +Account2.holderName + " Balance :" +Account2.balance);
    System.out.println("Holder Name :" +Account3.holderName + " Balance :" +Account3.balance + " Branch Name: " + Account3.branchName + " Branch Name:" +Account3.branchcode);
    System.out.println("Holder Name :" +Account4.holderName + " Balance :" +Account4.balance + " Branch Name: " + Account4.branchName + " Branch Name:" +Account4.branchcode);
}

}