class phone 
{
   public void call()
   {
    System.out.println("phone has a feature of call");
   }           
   public void sms()
   {
    System.out.println("phone has the feature of sms ");
   }
}
 interface icamera
 {
   public void record();
   public void click();
    
 }
 interface imusicplayer
 {
    public void play();
    public void stop();
 }

 class smartphone extends phone implements icamera,imusicplayer
 {
    public void videocall()
    {
        System.out.println("smartphone has the feature of videocall");
    }
    public void record(){ System.out.println("smartphone has the feature of record");}
    public void click(){ System.out.println("smartphone has the feature of clicking photos");}
    public void play(){ System.out.println("smartphone has the feature of play music");}
    public void stop(){ System.out.println("smartphone has the feature of stop music");}
}
 public class interfaceexm
{
    public static void main(String args[])
    {
        smartphone sp=new smartphone();
        sp.call();
        sp.sms();
        sp.record();
        sp.click();
        sp.play();
        sp.stop();
    }
}
