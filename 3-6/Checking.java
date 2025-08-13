class Checking
{
  public static void main (String args[])
{
  String s1 = "Manikya";
  String s2 = "Manikya";
  
  String s3 = "manikya";
  String s4 = new String("Manikya");
  
  String s5 = new String("Kodewala");
  String s6 = new String("Kodwala");
  
  System.out.println(s1.equals(s2));
  System.out.println(s3.equals(s2));
  System.out.println(s1.equals(s3));
  
  System.out.println(s4.equals(s1));
  System.out.println(s5.equals(s6));
  
  System.out.println(s1==s2);
  System.out.println(s2==s3);
  System.out.println(s3==s1);
  System.out.println(s4==s5);
  System.out.println(s1==s5);
  
  
  
}
}