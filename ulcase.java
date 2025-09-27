import java.util.*;
class ulcase
{
 public static void main(String args[])
 {
  Scanner s=new Scanner(System.in);
  String str;
  System.out.println("enter your name:");
  str=s.nextLine();
  int l;
  l=str.length();
  String uc,lc;
  uc=str.toUpperCase();
  lc=str.toLowerCase();
  System.out.println("size of string="+l);
  System.out.println("String in upper case="+uc);
  System.out.println("String in lower case="+lc);
  }
}
 