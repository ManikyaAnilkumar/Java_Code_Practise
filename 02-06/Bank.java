class Bank {
    int balance;
    String holderName;
    String branchName;
    String branchcode;

   
    public Bank(int _balance) {
        balance = _balance;
    }

    public Bank(int _balance, String _holderName) {
        balance = _balance;
        holderName = _holderName;
    }

  
    public Bank(String _holderName, String _branchName, String _branchcode) {
        this(8580); 
        holderName = _holderName;
        branchName = _branchName;
        branchcode = _branchcode;
    }

 
    public Bank(int _balance, String _holderName, String _branchName, String _branchcode) {
        balance = _balance;
        holderName = _holderName;
        branchName = _branchName;
        branchcode = _branchcode;
    }

    public static void main(String args[]) {
		
        Bank Account1 = new Bank(4500, "Manikya");
        Bank Account2 = new Bank(4000, "Rani");
        Bank Account3 = new Bank("Manikya", "Daman", "8500958");
        Bank Account4 = new Bank(85500, "Ishika", "Vapi", "8597550");
		

        System.out.println("Holder Name: " + Account1.holderName + "  Balance: " + Account1.balance);
        System.out.println("Holder Name: " + Account2.holderName + "  Balance: " + Account2.balance);
        System.out.println("Holder Name: " + Account3.holderName + "  Balance: " + Account3.balance + "  Branch: " + Account3.branchName + "  Branch Code: " + Account3.branchcode);
        System.out.println("Holder Name: " + Account4.holderName + "  Balance: " + Account4.balance + "  Branch: " + Account4.branchName + "  Branch Code: " + Account4.branchcode);
    }
}
