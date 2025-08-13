class Palindrome {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        int original = num;
        int rev = 0;

        while (num > 0) {
            int digit = num % 10;       // last digit
            rev = rev * 10 + digit;     // reverse number build
            num = num / 10;             // remove last digit
        }

        if (original == rev)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome");
    }
}
