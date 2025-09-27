
public class Main {
    public static void main(String args[])
    {
        String originalStr="Hello";
        String reversedStr="";
        System.out.println("original string is:"+originalStr);
        for(int i=0;i<originalStr.length();i++)
        {
            reversedStr=originalStr.charAt(i)+reversedStr;    
        }
    System.out.println("reversed string is:"+reversedStr);
    
}
}
